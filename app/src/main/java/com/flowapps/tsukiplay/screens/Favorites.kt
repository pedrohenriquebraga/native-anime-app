package com.flowapps.tsukiplay.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.flowapps.tsukiplay.components.AnimeCardRowComponent
import com.flowapps.tsukiplay.components.SearchComponent
import com.flowapps.tsukiplay.data.models.AnimeImage
import com.flowapps.tsukiplay.data.models.AnimeItem
import com.flowapps.tsukiplay.data.models.FavoriteItem
import com.flowapps.tsukiplay.data.models.Favorites
import com.flowapps.tsukiplay.data.models.ImageFormat
import com.flowapps.tsukiplay.ui.theme.TsukiPlayTheme

@Composable
fun FavoritesScreen(
    modifier: Modifier = Modifier,
    favorites: Favorites,
    onAnimePress: (id: Int) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    val filteredFavorites = if (searchQuery.isBlank()) {
        favorites.data
    } else {
        favorites.data.filter { it.title.contains(searchQuery, ignoreCase = true) }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(vertical = 12.dp, horizontal = 8.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        item {
            SearchComponent(
                searchQuery = searchQuery,
                onValueChange = { searchQuery = it },
                onSearch = {},
                onClearSearch = { searchQuery = "" }
            )
        }

        if (filteredFavorites.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 64.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (favorites.data.isEmpty()) "Nenhum anime favoritado" else "Nenhum anime encontrado",
                        color = Color.Gray,
                        fontSize = 16.sp
                    )
                }
            }
        } else {
            items(filteredFavorites, key = { it.id }) { item ->
                val animeItem = AnimeItem(
                    id = item.id,
                    titles = emptyList(),
                    title = item.title,
                    titleEnglish = item.title,
                    titleJapanese = null,
                    titleSynonyms = null,
                    genres = null,
                    url = "",
                    images = AnimeImage(
                        jpg = ImageFormat(url = item.imageUrl ?: "", smallImageUrl = item.imageUrl ?: "", largeImageUrl = item.imageUrl ?: ""),
                        webp = ImageFormat(url = item.imageUrl ?: "", smallImageUrl = item.imageUrl ?: "", largeImageUrl = item.imageUrl ?: "")
                    ),
                    type = "",
                    episodes = item.episodes,
                    year = item.year,
                    duration = "",
                    rating = "",
                    trailer = null
                )
                AnimeCardRowComponent(
                    anime = animeItem,
                    onAnimePress = onAnimePress
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FavoritesPreview() {
    TsukiPlayTheme {
        FavoritesScreen(
            favorites = Favorites(
                data = listOf(
                    FavoriteItem(
                        id = 1,
                        title = "Cowboy Bebop",
                        episodes = 26,
                        year = 1998,
                        imageUrl = null
                    )
                )
            ),
            onAnimePress = {}
        )
    }
}
