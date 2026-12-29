package com.flowapps.tsukiplay.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.flowapps.tsukiplay.components.AnimesSliderComponent
import com.flowapps.tsukiplay.components.FeaturedAnimeSliderComponent
import com.flowapps.tsukiplay.data.models.AnimeItem
import com.flowapps.tsukiplay.data.models.AnimeImage
import com.flowapps.tsukiplay.data.models.AnimeUIState
import com.flowapps.tsukiplay.data.models.Title
import com.flowapps.tsukiplay.data.models.toAnimeItem
import com.flowapps.tsukiplay.ui.theme.TsukiPlayTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onAnimePress: (id: Int) -> Unit,
    uiState: AnimeUIState,
    onRetry: () -> Unit
) {


    when (uiState) {
        is AnimeUIState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is AnimeUIState.Error -> {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = uiState.message)
                Spacer(modifier = Modifier.height(12.dp))
                Button(onClick = onRetry) {
                    Text("Tentar novamente")
                }
            }
        }

        is AnimeUIState.Success -> {
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
            ) {
                item {
                FeaturedAnimeSliderComponent(animes = uiState.topAnimes.shuffled().take(10), onAnimePress = onAnimePress)
                    AnimesSliderComponent(
                        title = "Popular",
                        animes = uiState.topAnimes,
                        onAnimePress = onAnimePress
                    )
                    AnimesSliderComponent(
                        title = "Recomendados",
                        animes = uiState.recommendations.shuffled().map { it.toAnimeItem() },
                        onAnimePress = onAnimePress
                    )
                }
            }
        }
    }
}