package com.flowapps.AnimeApp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import com.flowapps.AnimeApp.data.views.SettingsViewModel
import com.flowapps.AnimeApp.navigation.AppNavigation
import com.flowapps.AnimeApp.ui.theme.TsukiPlayTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val settingsViewModel: SettingsViewModel = viewModel()
            val settings by settingsViewModel.settingsState.collectAsState()

            TsukiPlayTheme(darkTheme = settings.darkMode) {
                AppNavigation()
            }
        }
    }
}