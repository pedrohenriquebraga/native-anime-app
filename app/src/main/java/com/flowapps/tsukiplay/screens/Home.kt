package com.flowapps.tsukiplay.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.flowapps.tsukiplay.components.AnimesSliderComponent
import com.flowapps.tsukiplay.components.FeaturedAnimeSliderComponent
import com.flowapps.tsukiplay.components.HeaderComponent
import com.flowapps.tsukiplay.models.AnimeItem
import com.flowapps.tsukiplay.models.Image
import com.flowapps.tsukiplay.models.Title
import com.flowapps.tsukiplay.ui.theme.TsukiPlayTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onAnimePress: (anime: AnimeItem) -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        item {
            FeaturedAnimeSliderComponent()
            AnimesSliderComponent(
                title = "Popular",
                animes = sampleAnimes,
                onAnimePress = onAnimePress
            )
            AnimesSliderComponent(
                title = "Recomendados",
                animes = sampleAnimes,
                onAnimePress = {}
            )
        }
    }
}

private val sampleAnimes = listOf(
    AnimeItem(
        mal_id = "1",
        title = Title(title = "Diário de uma apotecária", type = "English"),
        images = listOf(
            Image(
                jpg = "https://a.storyblok.com/f/178900/1920x1080/93e02821f5/the-apothecary-diaries-season-3-key-art.png/m/1200x0/filters:quality(95)format(webp)",
                webp = ""
            )
        )
    ),
    AnimeItem(
        mal_id = "2",
        title = Title(title = "Diário de uma apotecária Temporada 3", type = "English"),
        images = listOf(
            Image(
                jpg = "https://a.storyblok.com/f/178900/1920x1080/93e02821f5/the-apothecary-diaries-season-3-key-art.png/m/1200x0/filters:quality(95)format(webp)",
                webp = ""
            )
        )
    ),
    AnimeItem(
        mal_id = "2",
        title = Title(title = "Diário de uma apotecária Temporada 3", type = "English"),
        images = listOf(
            Image(
                jpg = "https://a.storyblok.com/f/178900/1920x1080/93e02821f5/the-apothecary-diaries-season-3-key-art.png/m/1200x0/filters:quality(95)format(webp)",
                webp = ""
            )
        )
    )
)

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    TsukiPlayTheme {
        HomeScreen(onAnimePress = {})
    }
}
