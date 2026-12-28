package com.flowapps.tsukiplay.data.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.flowapps.tsukiplay.data.remote.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface AnimeUIState {
    data object Loading : AnimeUIState
    data class Success(
        val topAnimes: List<AnimeItem>,
        val recommendations: List<AnimeEntry>
    ) : AnimeUIState

    data class Error(val message: String) : AnimeUIState
}

class AnimeViewModel() : ViewModel() {
    private val _uiState = MutableStateFlow<AnimeUIState>(AnimeUIState.Loading)
    val uiState: StateFlow<AnimeUIState> = _uiState.asStateFlow()

    init {
        loadHomeData()
    }

    fun loadHomeData() {
        viewModelScope.launch {
            _uiState.value = AnimeUIState.Loading
            try {
                val topResponse = RetrofitClient.api.getTopAnimes(30)
                val recResponse = RetrofitClient.api.getRecommendationsAnimes(30)

                val recommended = recResponse.data
                    .flatMap { it.entry }

                _uiState.value = AnimeUIState.Success(
                    topAnimes = topResponse.data,
                    recommendations = recommended
                )
            } catch (e: Exception) {
                _uiState.value = AnimeUIState.Error(e.localizedMessage ?: "Não foi possível carregar os dados da Home")
            }
        }
    }

}