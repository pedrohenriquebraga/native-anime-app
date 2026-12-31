package com.flowapps.tsukiplay.data.views

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.flowapps.tsukiplay.data.models.AnimeEntry
import com.flowapps.tsukiplay.data.models.AnimeGenre
import com.flowapps.tsukiplay.data.models.AnimeItem
import com.flowapps.tsukiplay.data.models.NewsItem
import com.flowapps.tsukiplay.data.remote.RetrofitClient
import com.flowapps.tsukiplay.services.TranslationService
import com.flowapps.tsukiplay.stores.SettingsDataStore
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

sealed interface AnimeUIState {
    data object Loading : AnimeUIState
    data class Success(
        val topAnimes: List<AnimeItem>, val recommendations: List<AnimeEntry>
    ) : AnimeUIState

    data class Error(val message: String) : AnimeUIState
}

sealed interface AnimeDetailsState {
    data object Loading : AnimeDetailsState
    data class Success(val details: AnimeItem, val news: List<NewsItem>) : AnimeDetailsState
    data class Error(val message: String) : AnimeDetailsState
}

sealed interface AnimeExplorerState {
    data object Loading : AnimeExplorerState
    data class Success(
        val genres: List<AnimeGenre>, val news: List<NewsItem>, val seasonNow: List<AnimeItem>
    ) : AnimeExplorerState

    data class Error(val message: String) : AnimeExplorerState
}

sealed interface SearchUiState {
    data object Idle : SearchUiState
    data object Loading : SearchUiState
    data class Success(val search: List<AnimeItem>) : SearchUiState
    data class Error(val message: String) : SearchUiState
}

class AnimeViewModel(application: Application) : AndroidViewModel(application) {

    private val settingsDataStore = SettingsDataStore(application)

    private val _uiState = MutableStateFlow<AnimeUIState>(AnimeUIState.Loading)
    val uiState: StateFlow<AnimeUIState> = _uiState.asStateFlow()

    private val _detailState = MutableStateFlow<AnimeDetailsState>(AnimeDetailsState.Loading)
    val detailState: StateFlow<AnimeDetailsState> = _detailState.asStateFlow()

    private val _explorerState = MutableStateFlow<AnimeExplorerState>(AnimeExplorerState.Loading)
    val explorerState: StateFlow<AnimeExplorerState> = _explorerState.asStateFlow()

    private val _searchState = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val searchState: StateFlow<SearchUiState> = _searchState.asStateFlow()

    private val detailsCache = mutableMapOf<Int, AnimeDetailsState.Success>()

    init {
        loadHomeData()
        loadExplorer()
    }

    fun loadHomeData(forceRefresh: Boolean = false) {
        if (!forceRefresh && _uiState.value is AnimeUIState.Success) {
            return
        }

        viewModelScope.launch {
            _uiState.value = AnimeUIState.Loading
            try {
                val settings = settingsDataStore.settingsFlow.first()
                val sfw = (!settings.showNSFW).toString()

                coroutineScope {
                    val topDeferred = async {
                        RetrofitClient.api.getTopAnimes(limit = 30, sfw = sfw)
                    }
                    val recDeferred = async {
                        RetrofitClient.api.getRecommendationsAnimes(limit = 30, sfw = sfw)
                    }

                    val topResponse = topDeferred.await()
                    val recResponse = recDeferred.await()

                    val recommended = recResponse.data.flatMap { it.entry }

                    _uiState.value = AnimeUIState.Success(
                        topAnimes = topResponse.data, recommendations = recommended
                    )
                }
            } catch (e: Exception) {
                _uiState.value = AnimeUIState.Error(
                    e.localizedMessage ?: "Não foi possível carregar os dados da Home"
                )
            }
        }
    }

    fun loadAnimeDetails(id: Int, forceRefresh: Boolean = false) {
        val cached = detailsCache[id]
        if (!forceRefresh && cached != null) {
            _detailState.value = cached
            return
        }

        viewModelScope.launch {
            _detailState.value = AnimeDetailsState.Loading
            val settings = settingsDataStore.settingsFlow.first()

            try {
                coroutineScope {
                    val detailsDeferred = async { RetrofitClient.api.getAnimeById(id) }
                    val newsDeferred = async { RetrofitClient.api.getAnimeNewsById(id) }

                    val animeDetailsResponse = detailsDeferred.await()
                    val animeNewsResponse = newsDeferred.await()

                    var animeDetails = animeDetailsResponse.data
                    var animeNews = animeNewsResponse.data

                    if (settings.translate) {
                        val translator = TranslationService()

                        val synopsisJob = async {
                            if (!animeDetails.synopsis.isNullOrBlank()) {
                                translator.translate(animeDetails.synopsis)
                            } else null
                        }

                        val newsJobs = animeNews.map { news ->
                            async {
                                val limitedExcerpt = news.excerpt.take(200)
                                val titleDeferred = async { translator.translate(news.title) }
                                val excerptDeferred = async { translator.translate(limitedExcerpt) }

                                val translatedTitle = titleDeferred.await()
                                val translatedExcerpt = excerptDeferred.await()

                                news.copy(
                                    title = if (!translatedTitle.isNullOrBlank()) translatedTitle else news.title,
                                    excerpt = if (!translatedExcerpt.isNullOrBlank()) translatedExcerpt else limitedExcerpt
                                )
                            }
                        }

                        val translatedSynopsis = synopsisJob.await()
                        animeNews = newsJobs.awaitAll()

                        if (!translatedSynopsis.isNullOrBlank()) {
                            animeDetails = animeDetails.copy(synopsis = translatedSynopsis)
                        }

                        translator.close()
                    }

                    val successState = AnimeDetailsState.Success(
                        details = animeDetails, news = animeNews
                    )
                    detailsCache[id] = successState
                    _detailState.value = successState
                }
            } catch (e: Exception) {
                _detailState.value = AnimeDetailsState.Error(
                    e.localizedMessage ?: "Não foi possível carregar os detalhes"
                )
            }
        }
    }

    fun loadExplorer(forceRefresh: Boolean = false) {
        if (!forceRefresh && _explorerState.value is AnimeExplorerState.Success) {
            return
        }

        viewModelScope.launch {
            _explorerState.value = AnimeExplorerState.Loading
            try {
                val settings = settingsDataStore.settingsFlow.first()
                val sfw = (!settings.showNSFW).toString()

                coroutineScope {
                    val genresDeferred = async { RetrofitClient.api.getAnimeGenres(sfw = sfw) }
                    val newsDeferred = async { RetrofitClient.api.getNews() }
                    val seasonNowDeferred =
                        async { RetrofitClient.api.getAnimeSeasonsNow(sfw = sfw) }

                    val genresResponse = genresDeferred.await()
                    val newsResponse = newsDeferred.await()
                    val seasonNowResponse = seasonNowDeferred.await()

                    var genres = genresResponse.data
                    var news = newsResponse.data
                    val seasonNow = seasonNowResponse.data

                    if (settings.translate) {
                        val translator = TranslationService()

                        val genresJobs = genres.map { genre ->
                            async {
                                val translated = translator.translate(genre.name)
                                if (!translated.isNullOrBlank()) {
                                    genre.copy(name = translated)
                                } else genre
                            }
                        }

                        val newsJobs = news.map { newsItem ->
                            async {
                                val limitedExcerpt = newsItem.excerpt.take(200)
                                val titleDeferred = async { translator.translate(newsItem.title) }
                                val excerptDeferred = async { translator.translate(limitedExcerpt) }

                                val translatedTitle = titleDeferred.await()
                                val translatedExcerpt = excerptDeferred.await()

                                newsItem.copy(
                                    title = if (!translatedTitle.isNullOrBlank()) translatedTitle else newsItem.title,
                                    excerpt = if (!translatedExcerpt.isNullOrBlank()) translatedExcerpt else limitedExcerpt
                                )
                            }
                        }

                        genres = genresJobs.awaitAll()
                        news = newsJobs.awaitAll()
                        translator.close()
                    }

                    _explorerState.value = AnimeExplorerState.Success(
                        genres = genres,
                        news = news,
                        seasonNow = seasonNow
                    )
                }
            } catch (e: Exception) {
                _explorerState.value = AnimeExplorerState.Error(
                    e.localizedMessage ?: "Não foi possível carregar o explorar"
                )
            }
        }
    }

    fun searchAnime(query: String? = null, genreId: Int? = null) {
        if (query.isNullOrEmpty() && genreId == null) {
            _searchState.value = SearchUiState.Idle
        } else {
            viewModelScope.launch {
                _searchState.value = SearchUiState.Loading
                try {
                    val response = RetrofitClient.api.searchAnimesByQueryOrGenre(
                        q = query?.trim(), genre = genreId
                    )
                    _searchState.value = SearchUiState.Success(response.data ?: emptyList())
                } catch (e: Exception) {
                    _searchState.value = SearchUiState.Error(
                        e.localizedMessage ?: "Não foi possível realizar a busca"
                    )
                }
            }
        }
    }

    fun clearSearch() {
        _searchState.value = SearchUiState.Idle
    }
}
