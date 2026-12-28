package com.flowapps.tsukiplay.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.flowapps.tsukiplay.R
import com.flowapps.tsukiplay.models.AnimeItem
import com.flowapps.tsukiplay.models.Image
import com.flowapps.tsukiplay.models.Title
import com.flowapps.tsukiplay.ui.theme.TsukiPlayTheme

@Composable
fun AnimesSliderComponent(
    modifier: Modifier = Modifier,
    animes: List<AnimeItem>,
    onAnimePress: (anime: AnimeItem) -> Unit,
    title: String
) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(animes) { anime ->
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .padding(8.dp)
                        .clickable(onClick = {})
                ) {
                    AsyncImage(
                        model = if (LocalInspectionMode.current) R.drawable.placeholder else anime.images[0].jpg,
                        placeholder = painterResource(R.drawable.placeholder),
                        error = painterResource(R.drawable.placeholder),
                        contentDescription = "Anime",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .height(250.dp)
                            .width(150.dp)
                            .clip(RoundedCornerShape(24.dp))
                    )
                    Text(
                        text = anime.title.title,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 16.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.width(150.dp).height(40.dp),
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "2026 . 23 episódios",
                        fontWeight = FontWeight.Normal,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun AnimesSliderPreview() {
    TsukiPlayTheme() {
        AnimesSliderComponent(
            title = "Popular",
            animes = listOf(
                AnimeItem(
                    mal_id = "123",
                    title = Title(
                        title = "Diário de uma apotecária",
                        type = "English"
                    ),
                    images = listOf(
                        Image(
                            jpg = "https://a.storyblok.com/f/178900/1920x1080/93e02821f5/the-apothecary-diaries-season-3-key-art.png/m/1200x0/filters:quality(95)format(webp)",
                            webp = ""
                        )
                    )
                ),

                AnimeItem(
                    mal_id = "123",
                    title = Title(
                        title = "Diário de uma apotecária Temporada 3",
                        type = "English"
                    ),
                    images = listOf(
                        Image(
                            jpg = "https://a.storyblok.com/f/178900/1920x1080/93e02821f5/the-apothecary-diaries-season-3-key-art.png/m/1200x0/filters:quality(95)format(webp)",
                            webp = ""
                        )
                    )
                ),

                AnimeItem(
                    mal_id = "123",
                    title = Title(
                        title = "Diário de uma apotecária",
                        type = "English"
                    ),
                    images = listOf(
                        Image(
                            jpg = "https://a.storyblok.com/f/178900/1920x1080/93e02821f5/the-apothecary-diaries-season-3-key-art.png/m/1200x0/filters:quality(95)format(webp)",
                            webp = ""
                        )
                    )
                ),

                AnimeItem(
                    mal_id = "123",
                    title = Title(
                        title = "Diário de uma apotecária",
                        type = "English"
                    ),
                    images = listOf(
                        Image(
                            jpg = "https://a.storyblok.com/f/178900/1920x1080/93e02821f5/the-apothecary-diaries-season-3-key-art.png/m/1200x0/filters:quality(95)format(webp)",
                            webp = ""
                        )
                    )
                )
            ),
            onAnimePress = {}
        )
    }
}