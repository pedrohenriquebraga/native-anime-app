package com.flowapps.tsukiplay.data.views

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.flowapps.tsukiplay.data.models.AppSettings
import com.flowapps.tsukiplay.stores.SettingsDataStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SettingsViewModel(application: Application) : AndroidViewModel(application) {
    private val settingsDataStore = SettingsDataStore(application)
    private val _settingsState = MutableStateFlow(AppSettings())
    val settingsState = _settingsState.asStateFlow()

    init {
        viewModelScope.launch {
            settingsDataStore.settingsFlow.collect { savedSettings ->
                _settingsState.value = savedSettings
            }
        }
    }

    fun updateSettings(settings: AppSettings) {
        viewModelScope.launch {
            val savedSettings = settingsDataStore.saveSettings(settings)
            _settingsState.value = savedSettings
        }
    }
}
