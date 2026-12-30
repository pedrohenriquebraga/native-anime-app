package com.flowapps.tsukiplay.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.flowapps.tsukiplay.components.SettingSwitchItemComponent
import com.flowapps.tsukiplay.data.models.AppSettings
import com.flowapps.tsukiplay.ui.theme.TsukiPlayTheme

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    onUpdateSetting: (newSettings: AppSettings) -> Unit = {},
    settings: AppSettings = AppSettings()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(vertical = 12.dp, horizontal = 22.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SettingSwitchItemComponent(
            title = "Modo Escuro",
            enabled = settings.darkMode,
            onUpdate = { enabled ->
                onUpdateSetting(settings.copy(darkMode = enabled))
            })
        SettingSwitchItemComponent(
            title = "Traduzir textos",
            enabled = settings.translate,
            onUpdate = { enabled ->
                onUpdateSetting(settings.copy(translate = enabled))
            }
        )
        SettingSwitchItemComponent(
            title = "Exibir conteúdo adulto",
            enabled = settings.showNSFW,
            onUpdate = { enabled ->
                onUpdateSetting(settings.copy(showNSFW = enabled))
            })
        Text(
            text = "Políticas de Privacidade",
            modifier = Modifier
                .clickable(onClick = {})
                .padding(top = 10.dp)
        )
    }
}

@Preview
@Composable
fun SettingsScreenPreview() {
    TsukiPlayTheme() {
        SettingsScreen()
    }
}