package com.flowapps.tsukiplay.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.magnifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.StarRate
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.flowapps.tsukiplay.R
import com.flowapps.tsukiplay.components.NewsSliderComponent
import com.flowapps.tsukiplay.components.TrailerPlayerComponent
import com.flowapps.tsukiplay.data.models.AnimeGenre
import com.flowapps.tsukiplay.data.models.AnimeImage
import com.flowapps.tsukiplay.data.models.AnimeItem
import com.flowapps.tsukiplay.data.models.ImageFormat
import com.flowapps.tsukiplay.data.models.NewsImageFormat
import com.flowapps.tsukiplay.data.models.NewsImages
import com.flowapps.tsukiplay.data.models.NewsItem
import com.flowapps.tsukiplay.data.models.TrailerData
import com.flowapps.tsukiplay.data.views.AnimeDetailsState
import com.flowapps.tsukiplay.ui.theme.TsukiPlayTheme

@Composable
fun AnimeDetailsScreen(
    modifier: Modifier = Modifier,
    detailsState: AnimeDetailsState,
    onLoadDetails: (animeId: Int) -> Unit,
    onTitleChange: (title: String) -> Unit,
    animeId: Int,
    isFavorite: Boolean = false,
    onToggleFavorite: () -> Unit = {}
) {
    var textCollapsed by remember { mutableStateOf(true) }

    LaunchedEffect(animeId) {
        onTitleChange("Carregando...")
        onLoadDetails(animeId)
    }

    LaunchedEffect(detailsState) {
        if (detailsState is AnimeDetailsState.Success)
            onTitleChange(detailsState.details.titleEnglish ?: detailsState.details.title)
    }

    when (detailsState) {
        is AnimeDetailsState.Loading -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is AnimeDetailsState.Error -> {
            Column(
                Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(detailsState.message)
                Button(onClick = { onLoadDetails(animeId) }) {
                    Text("Tentar novamente")
                }
            }
        }

        is AnimeDetailsState.Success -> {
            val anime = detailsState.details
            val news = detailsState.news
            val genres = if (!anime.genres.isNullOrEmpty())
                anime.genres.map { it -> it.name }
                    .joinToString(", ")
            else ""

            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(600.dp)

                    ) {
                        AsyncImage(
                            model = if (LocalInspectionMode.current) R.drawable.placeholder else anime.images.jpg.largeImageUrl,
                            placeholder = painterResource(R.drawable.placeholder),
                            error = painterResource(R.drawable.placeholder),
                            contentDescription = "Anime",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        0.0f to Color.Transparent,
                                        0.4f to Color.Transparent,
                                        0.75f to MaterialTheme.colorScheme.background.copy(alpha = 0.7f),
                                        1.0f to MaterialTheme.colorScheme.background
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                                horizontalArrangement = Arrangement.End
                            ) {
                                FilledIconButton(
                                    onClick = onToggleFavorite,
                                    modifier = Modifier.size(64.dp),
                                    colors = IconButtonDefaults.filledIconButtonColors(
                                        containerColor = if (isFavorite) MaterialTheme.colorScheme.primary else  MaterialTheme.colorScheme.surfaceContainer,
                                        contentColor = if (isFavorite) MaterialTheme.colorScheme.onPrimary else  MaterialTheme.colorScheme.onSurface
                                    )
                                ) {
                                    Icon(
                                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                        contentDescription = "Favoritar",
                                    )
                                }
                            }
                            Text(
                                text = anime.titleEnglish ?: anime.title,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground,
                                fontSize = 24.sp,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${anime.year} | $genres",
                                fontWeight = FontWeight.Light,
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.StarRate,
                                    contentDescription = "Nota anime",
                                    tint = Color(0xFFFED000),
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = " ${anime.score} de 10",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Light,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                    Column(
                        modifier = Modifier
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {

                        Column() {
                            Text(
                                text = anime.synopsis ?: "",
                                fontSize = 14.sp,
                                maxLines = if (textCollapsed) 4 else Int.MAX_VALUE
                            )

                            Text(
                                text = if (textCollapsed) "Ver mais" else "Ver menos",
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .clickable(
                                        onClick = {
                                            textCollapsed = !textCollapsed
                                        }
                                    )
                                    .padding(top = 6.dp)
                            )
                        }

                        Text(
                            text = "Trailer",
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp
                        )

                        if (anime.trailer != null)
                            TrailerPlayerComponent(
                                youtubeId = anime.trailer.youtubeId ?: ""
                            )


                        if (news.isNotEmpty()) {
                            Text(
                                text = "Noticías",
                                fontWeight = FontWeight.Bold,
                                fontSize = 24.sp
                            )
                            NewsSliderComponent(news)

                        }
                    }
                }
            }
        }
    }


}

@Preview(showBackground = true)
@Composable
fun AnimeDetailsPreview() {
    TsukiPlayTheme {
        val sampleAnime = AnimeItem(
            id = 1,
            titles = emptyList(),
            title = "Cowboy Bebop",
            titleEnglish = "Cowboy Bebop",
            titleJapanese = "カウボーイビバップ",
            titleSynonyms = null,
            genres = listOf(
                AnimeGenre(id = 1, name = "Action", url = "", count = null),
                AnimeGenre(id = 2, name = "Sci-Fi", url = "", count = null),
                AnimeGenre(id = 3, name = "Adventure", url = "", count = null)
            ),
            url = "",
            images = AnimeImage(
                jpg = ImageFormat(url = "", smallImageUrl = "", largeImageUrl = ""),
                webp = ImageFormat(url = "", smallImageUrl = "", largeImageUrl = "")
            ),
            type = "TV",
            episodes = 26,
            year = 1998,
            duration = "24 min per ep",
            rating = "R - 17+ (violence & profanity)",
            subtitle = null,
            synopsis = "Enter a world of bounty hunters, spaceships, and futuristic jazz in Cowboy Bebop. Follow Spike Spiegel and Jet Black as they traverse the solar system in search of bounties, facing ghosts from their pasts while trying to make a living.",
            score = 8.75,
            trailer = TrailerData(youtubeId = "gPyj3i8cbSE")
        )

        val sampleNews = listOf(
            NewsItem(
                id = 1,
                url = "",
                title = "Cowboy Bebop Anniversary Announced",
                date = "2023-10-01",
                author = "AnimeNewsBot",
                authorUrl = "",
                forumUrl = "",
                images = NewsImages(jpg = NewsImageFormat(url = null)),
                comments = 42,
                excerpt = "A special anniversary event for Cowboy Bebop has been announced with new merchandise and screenings."
            )
        )

        AnimeDetailsScreen(
            detailsState = AnimeDetailsState.Success(
                details = sampleAnime,
                news = sampleNews
            ),
            onLoadDetails = {},
            onTitleChange = {},
            animeId = 1
        )
    }
}
