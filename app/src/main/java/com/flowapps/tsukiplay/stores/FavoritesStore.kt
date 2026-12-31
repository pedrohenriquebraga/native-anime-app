package com.flowapps.tsukiplay.stores

import android.content.Context
import androidx.compose.runtime.collectAsState
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.flowapps.tsukiplay.data.models.AppSettings
import com.flowapps.tsukiplay.data.models.FavoriteItem
import com.flowapps.tsukiplay.data.models.Favorites
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json


private val Context.dataStore by preferencesDataStore("favorites_prefs")

class FavoritesStore(private val context: Context) {
    private val favoritesKey = stringPreferencesKey("favorites_json")
    val favoritesFlow: Flow<Favorites> = context.dataStore.data.map { prefs ->
        val json = prefs[favoritesKey]
        if (!json.isNullOrBlank()) {
            runCatching { Json.decodeFromString<Favorites>(json) }.getOrDefault(Favorites(data = emptyList()))
        } else {
            Favorites(data = emptyList())
        }
    }

    suspend fun isFavorite(id: Int): Boolean {
        val preferences = context.dataStore.data.first()
        val json = preferences[favoritesKey]

        if (json.isNullOrBlank()) return false

        val favorites = runCatching {
            Json.decodeFromString<Favorites>(json)
        }.getOrDefault(Favorites(data = emptyList()))

        return favorites.data.any { it.id == id }
    }

    suspend fun updateFavorites(transform: (Favorites) -> Favorites) {
        context.dataStore.edit { prefs ->
            val json = prefs[favoritesKey]
            val current = if (json != null) {
                runCatching { Json.decodeFromString<Favorites>(json) }.getOrDefault(Favorites(emptyList()))
            } else {
                Favorites(emptyList())
            }
            val updated = transform(current)
            prefs[favoritesKey] = Json.encodeToString(updated)
        }
    }
}