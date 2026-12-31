package com.flowapps.tsukiplay.data.views

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.flowapps.tsukiplay.data.models.FavoriteItem
import com.flowapps.tsukiplay.data.models.Favorites
import com.flowapps.tsukiplay.stores.FavoritesStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {
    private val favoritesStore = FavoritesStore(application)

    private val _favoritesState = MutableStateFlow(Favorites(emptyList()))
    val favoritesState = _favoritesState.asStateFlow()

    init {
        viewModelScope.launch {
            favoritesStore.favoritesFlow.collect { favorites ->
                _favoritesState.value = favorites
            }
        }
    }

    fun toggleFavorite(item: FavoriteItem) {
        viewModelScope.launch {
            favoritesStore.updateFavorites { current ->
                val exists = current.data.any { it.id == item.id }
                val newList = if (exists) {
                    current.data.filter { it.id != item.id }
                } else {
                    current.data + item
                }
                Favorites(newList)
            }
        }
    }

    suspend fun isFavorite(id: Int): Boolean {
        return favoritesStore.isFavorite(id)
    }
}
