package com.flowapps.tsukiplay.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.flowapps.tsukiplay.R
import com.flowapps.tsukiplay.components.AnimeCardRowComponent
import com.flowapps.tsukiplay.components.AnimesSliderComponent
import com.flowapps.tsukiplay.components.NewsSliderComponent
import com.flowapps.tsukiplay.components.SearchComponent
import com.flowapps.tsukiplay.data.views.AnimeExplorerState
import com.flowapps.tsukiplay.data.views.SearchUiState
import com.flowapps.tsukiplay.ui.theme.TsukiPlayTheme

@Composable
fun ExplorerScreen(
    modifier: Modifier = Modifier,
    explorerState: AnimeExplorerState,
    searchState: SearchUiState = SearchUiState.Idle,
    onSearch: (query: String?, genreId: Int?) -> Unit = { _, _ -> },
    onClearSearch: () -> Unit = {},
    onLoadExplorer: () -> Unit = {},
    onAnimePress: (id: Int) -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    var visibleGenres by remember { mutableStateOf(6) }
    var selectedGenreName by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        onLoadExplorer()
    }

    when (explorerState) {
        is AnimeExplorerState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is AnimeExplorerState.Error -> {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = explorerState.message)
                Spacer(modifier = Modifier.height(12.dp))
                Button(onClick = { onLoadExplorer() }) {
                    Text("Tentar novamente")
                }
            }
        }

        is AnimeExplorerState.Success -> {
            val genres = explorerState.genres.sortedBy { it.name }
            val news = explorerState.news
            val seasonNow = explorerState.seasonNow

            LazyColumn(
                contentPadding = PaddingValues(vertical = 12.dp),
                modifier = modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    SearchComponent(
                        searchQuery = searchQuery,
                        onSearch = {
                            selectedGenreName = null
                            onSearch(searchQuery.trim(), null)
                        },
                        onClearSearch = {
                            searchQuery = ""
                        },
                        onKeyboardSearch = {
                            if (searchQuery.isNotBlank()) {
                                selectedGenreName = null
                                onSearch(searchQuery.trim(), null)
                            }
                        },
                        onValueChange = { value ->
                            searchQuery = value
                            if (value.isBlank() && selectedGenreName == null) {
                                onClearSearch()
                            }
                        }
                    )
                }

                if (searchState !is SearchUiState.Idle || selectedGenreName != null) {
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val filterTitle = when {
                                selectedGenreName != null -> "Gênero: $selectedGenreName"
                                searchQuery.isNotBlank() -> "Busca: \"$searchQuery\""
                                else -> "Resultados da busca"
                            }
                            Text(
                                text = filterTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.weight(1f)
                            )

                            Button(
                                onClick = {
                                    searchQuery = ""
                                    selectedGenreName = null
                                    onClearSearch()
                                },
                                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.errorContainer,
                                    contentColor = MaterialTheme.colorScheme.onErrorContainer
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = "Limpar busca")
                            }
                        }
                    }
                }

                when (searchState) {
                    is SearchUiState.Loading -> {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(32.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator()
                            }
                        }
                    }

                    is SearchUiState.Error -> {
                        item {
                            Text(
                                text = searchState.message,
                                color = MaterialTheme.colorScheme.error,
                                modifier = Modifier.padding(horizontal = 12.dp)
                            )
                        }
                    }

                    is SearchUiState.Success -> {
                        if (searchState.search.isEmpty()) {
                            item {
                                Text(
                                    text = "Nenhum anime encontrado.",
                                    color = Color.Gray,
                                    modifier = Modifier.padding(horizontal = 12.dp)
                                )
                            }
                        } else {
                            items(searchState.search, key = { it.id }) { anime ->
                                AnimeCardRowComponent(onAnimePress = onAnimePress, anime = anime)
                            }
                        }
                    }

                    is SearchUiState.Idle -> {
                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                genres.take(visibleGenres).chunked(2).forEach { rowGenres ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        rowGenres.forEach { genre ->
                                            Column(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .height(100.dp)
                                                    .clip(RoundedCornerShape(8.dp))
                                                    .background(MaterialTheme.colorScheme.surfaceContainer)
                                                    .clickable {
                                                        searchQuery = ""
                                                        selectedGenreName = genre.name
                                                        onSearch(
                                                            null,
                                                            genre.id
                                                        ) // ajuste para genre.id se for esse o nome no seu AnimeGenre
                                                    }
                                                    .padding(12.dp)
                                            ) {
                                                Text(
                                                    text = genre.name,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                        }

                                        if (rowGenres.size == 1) {
                                            Spacer(modifier = Modifier.weight(1f))
                                        }
                                    }
                                }
                            }
                        }

                        if (genres.size > 6) {
                            item {
                                val hasMoreGenres = visibleGenres < genres.size
                                Box(
                                    modifier = Modifier.fillMaxWidth(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Button(
                                        onClick = {
                                            visibleGenres = if (hasMoreGenres) {
                                                (visibleGenres + 20).coerceAtMost(genres.size)
                                            } else {
                                                6
                                            }
                                        }
                                    ) {
                                        Icon(
                                            imageVector = if (hasMoreGenres) Icons.Default.ExpandMore else Icons.Default.ExpandLess,
                                            contentDescription = null
                                        )
                                        Text(text = if (hasMoreGenres) "Mostrar mais" else "Mostrar menos")
                                    }
                                }
                            }
                        }

                        item {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.padding(horizontal = 10.dp)
                            ) {
                                Text(
                                    text = "Notícias",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.padding(horizontal = 12.dp)
                                )
                                NewsSliderComponent(news)
                            }
                        }

                        item {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.padding(horizontal = 10.dp)
                            ) {
                                AnimesSliderComponent(
                                    animes = seasonNow,
                                    onAnimePress = onAnimePress,
                                    title = "Animes da temporada"
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ExplorerScreenPreview() {
    TsukiPlayTheme {
        ExplorerScreen(
            explorerState = AnimeExplorerState.Success(emptyList(), emptyList(), emptyList()),
            searchState = SearchUiState.Idle
        )
    }
}