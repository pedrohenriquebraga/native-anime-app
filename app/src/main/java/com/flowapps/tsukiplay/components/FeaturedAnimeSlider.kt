package com.flowapps.tsukiplay.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.BrushPainter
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
import com.flowapps.tsukiplay.ui.theme.TsukiPlayTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun FeaturedAnimeSliderComponent(
    modifier: Modifier = Modifier,
    animes: List<String> = listOf(
        "https://a.storyblok.com/f/178900/1920x1080/93e02821f5/the-apothecary-diaries-season-3-key-art.png/m/1200x0/filters:quality(95)format(webp)",
        "https://a.storyblok.com/f/178900/1920x1080/93e02821f5/the-apothecary-diaries-season-3-key-art.png/m/1200x0/filters:quality(95)format(webp)",
        "https://a.storyblok.com/f/178900/1920x1080/93e02821f5/the-apothecary-diaries-season-3-key-art.png/m/1200x0/filters:quality(95)format(webp)",
        "https://a.storyblok.com/f/178900/1920x1080/93e02821f5/the-apothecary-diaries-season-3-key-art.png/m/1200x0/filters:quality(95)format(webp)",
    )
) {
    if (animes.isEmpty()) return

    val pagerState = rememberPagerState(pageCount = { animes.size })

    LaunchedEffect(pagerState) {
        while (true) {
            delay(4000L.milliseconds)
            val nextPage = (pagerState.currentPage + 1) % animes.size
            pagerState.animateScrollToPage(nextPage)
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(16.dp),
            pageSpacing = 12.dp,
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
        ) { page ->
            val anime = animes[page]
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .clickable(onClick = {})
                    .clip(RoundedCornerShape(12.dp)),

                ) {
                AsyncImage(
                    model = if (LocalInspectionMode.current) R.drawable.placeholder else anime,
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
                                colors = listOf(
                                    Color.Transparent,
                                    MaterialTheme.colorScheme.background.copy(alpha = 0.75f)
                                ),
                                startY = 120f
                            )
                        )
                )
                Text(
                    text = "Diário de uma apotecária",
                    fontWeight = FontWeight.Bold,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
        ) {
            repeat(animes.size) { index ->
                val isSelected = pagerState.currentPage == index
                Box(
                    modifier = Modifier
                        .height(6.dp)
                        .width(if (isSelected) 12.dp else 6.dp)
                        .clip(CircleShape)
                        .background(if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f))
                ) {

                }
            }
        }
    }
}

@Preview
@Composable
fun FeaturedAnimeSliderPreview() {
    TsukiPlayTheme() {
        FeaturedAnimeSliderComponent()
    }
}