package com.flowapps.tsukiplay.screens

import android.content.res.Resources
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.flowapps.tsukiplay.components.FeaturedAnimeSliderComponent
import com.flowapps.tsukiplay.components.HeaderComponent
import com.flowapps.tsukiplay.ui.theme.TsukiPlayTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeaderComponent(title = "Bem-vindo")
        FeaturedAnimeSliderComponent()
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    TsukiPlayTheme() {
        HomeScreen()
    }
}