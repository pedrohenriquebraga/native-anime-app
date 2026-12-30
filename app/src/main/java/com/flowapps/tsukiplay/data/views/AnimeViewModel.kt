package com.flowapps.tsukiplay.data.views

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.flowapps.tsukiplay.data.models.AnimeEntry
import com.flowapps.tsukiplay.data.models.AnimeGenre
import com.flowapps.tsukiplay.data.models.AnimeItem
import com.flowapps.tsukiplay.data.models.NewsItem
import com.flowapps.tsukiplay.data.remote.RetrofitClient
import com.flowapps.tsukiplay.stores.SettingsDataStore
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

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

    init {
        loadHomeData()
    }

    fun loadHomeData() {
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

    fun loadAnimeDetails(id: Int) {
        viewModelScope.launch {
            _detailState.value = AnimeDetailsState.Loading
            try {
                coroutineScope {
                    val detailsDeferred = async { RetrofitClient.api.getAnimeById(id) }
                    val newsDeferred = async { RetrofitClient.api.getAnimeNewsById(id) }

                    val animeDetails = detailsDeferred.await()
                    val animeNews = newsDeferred.await()

                    _detailState.value = AnimeDetailsState.Success(
                        details = animeDetails.data, news = animeNews.data
                    )
                }
            } catch (e: Exception) {
                _detailState.value = AnimeDetailsState.Error(
                    e.localizedMessage ?: "Não foi possível carregar os detalhes"
                )
            }
        }
    }

    fun loadExplorer() {
        viewModelScope.launch {
            _explorerState.value = AnimeExplorerState.Loading
            try {
                val settings = settingsDataStore.settingsFlow.first()
                val sfw = (!settings.showNSFW).toString()

                coroutineScope {
                    val genresDeferred = async {
                        RetrofitClient.api.getAnimeGenres(sfw = sfw)
                    }
                    val newsDeferred = async {
                        RetrofitClient.api.getNews()
                    }
                    val seasonNowDeferred = async {
                        RetrofitClient.api.getAnimeSeasonsNow(sfw = sfw)
                    }

                    val genresResponse = genresDeferred.await()
                    val newsResponse = newsDeferred.await()
                    val seasonNowResponse = seasonNowDeferred.await()

                    _explorerState.value = AnimeExplorerState.Success(
                        genres = genresResponse.data,
                        news = newsResponse.data,
                        seasonNow = seasonNowResponse.data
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
                    _searchState.value = SearchUiState.Success(response.data)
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
