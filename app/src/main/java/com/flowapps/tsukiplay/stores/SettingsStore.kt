package com.flowapps.tsukiplay.stores

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.flowapps.tsukiplay.data.models.AppSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.dataStore by preferencesDataStore(name = "anime_settings_data")

class SettingsDataStore(private val context: Context) {
    private val settingsKey = stringPreferencesKey("settings_json")

    val settingsFlow: Flow<AppSettings> = context.dataStore.data.map { prefs ->
        val json = prefs[settingsKey]
        if (json != null) {
            runCatching { Json.decodeFromString<AppSettings>(json) }.getOrDefault(AppSettings())
        } else {
            AppSettings()
        }
    }


    suspend fun saveSettings(settings: AppSettings): AppSettings {
        context.dataStore.edit { prefs ->
            prefs[settingsKey] = Json.encodeToString(settings)
        }
        return settings
    }

    suspend fun updateSettings(transform: (AppSettings) -> AppSettings) {
        context.dataStore.edit { prefs ->
            val json = prefs[settingsKey]
            val current = if (json != null) {
                runCatching { Json.decodeFromString<AppSettings>(json) }.getOrDefault(AppSettings())
            } else {
                AppSettings()
            }
            val updated = transform(current)
            prefs[settingsKey] = Json.encodeToString(updated)
        }
    }
}
