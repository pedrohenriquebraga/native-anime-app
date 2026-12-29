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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.flowapps.tsukiplay.components.AnimesSliderComponent
import com.flowapps.tsukiplay.components.NewsSliderComponent
import com.flowapps.tsukiplay.data.models.AnimeExplorerState
import com.flowapps.tsukiplay.ui.theme.TsukiPlayTheme

@Composable
fun ExplorerScreen(
    modifier: Modifier = Modifier,
    explorerState: AnimeExplorerState,
    onLoadExplorer: () -> Unit = {},
    onAnimePress: (id: Int) -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    var visibleGenres by remember { mutableStateOf(6) }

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
            val genres = explorerState.genres
            val news = explorerState.news
            val seasonNow = explorerState.seasonNow

            LazyColumn(
                contentPadding = PaddingValues(vertical = 12.dp),
                modifier = modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // 1. INPUT DE BUSCA
                item {
                    val inputShape = RoundedCornerShape(
                        topStart = 16.dp,
                        bottomStart = 16.dp,
                        topEnd = 0.dp,
                        bottomEnd = 0.dp
                    )

                    val buttonShape = RoundedCornerShape(
                        topStart = 0.dp,
                        bottomStart = 0.dp,
                        topEnd = 16.dp,
                        bottomEnd = 16.dp
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            maxLines = 1,
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp)
                                .clip(inputShape),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                disabledIndicatorColor = Color.Transparent
                            ),
                            textStyle = TextStyle(fontSize = 18.sp),
                            label = { Text(text = "Pesquisar Anime") }
                        )

                        FilledIconButton(
                            onClick = { /* ação de busca */ },
                            enabled = searchQuery.isNotEmpty(),
                            shape = buttonShape,
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary,
                                disabledContainerColor = Color.Gray,
                                disabledContentColor = Color.White.copy(alpha = 0.7f)
                            ),
                            modifier = Modifier
                                .height(56.dp)
                                .width(60.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Pesquisar"
                            )
                        }
                    }
                }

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
                                            .padding(12.dp)
                                            .clickable(onClick = {})
                                    ) {
                                        Text(
                                            text = genre.name,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }

                                // Evita esticar o último card quando o total for ímpar
                                if (rowGenres.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }

                if (genres.isNotEmpty()) {
                    item {
                        val hasMoreGenres = visibleGenres < genres.size
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Button(
                                onClick = {
                                    if (hasMoreGenres) {
                                        visibleGenres =
                                            (visibleGenres + 12).coerceAtMost(genres.size)
                                    } else {
                                        visibleGenres = 6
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

@Preview(showBackground = true)
@Composable
fun ExplorerScreenPreview() {
    TsukiPlayTheme {
        ExplorerScreen(explorerState = AnimeExplorerState.Success(emptyList(), emptyList(), emptyList()))
    }
}
