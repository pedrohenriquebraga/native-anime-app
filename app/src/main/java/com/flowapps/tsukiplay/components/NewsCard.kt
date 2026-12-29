package com.flowapps.tsukiplay.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.flowapps.tsukiplay.R
import com.flowapps.tsukiplay.data.models.NewsItem
import com.flowapps.tsukiplay.ui.theme.TsukiPlayTheme

@Composable
fun NewsSliderComponent(
    news: List<NewsItem>
) {
    val uriHandler = LocalUriHandler.current

    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(news) { newsItem ->
            Column(
                modifier = Modifier
                    .padding(12.dp)
                    .width(250.dp)
            ) {
                AsyncImage(
                    model = if (LocalInspectionMode.current) R.drawable.placeholder else newsItem.images.jpg.url,
                    placeholder = painterResource(R.drawable.placeholder),
                    error = painterResource(R.drawable.placeholder),
                    contentDescription = "Anime",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .height(350.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                )
                Column(
                    modifier = Modifier
                        .padding(top = 12.dp)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = newsItem.title,
                        fontSize = 14.sp,
                        lineHeight = 12.sp,
                        maxLines = 2,
                        fontWeight = FontWeight.Bold,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.height(30.dp)
                    )

                    Text(
                        text = newsItem.excerpt,
                        fontSize = 14.sp,
                        lineHeight = 15.sp,
                        maxLines = 5,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.height(80.dp)
                    )

                    Button(
                        onClick = {
                            uriHandler.openUri(newsItem.forumUrl)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 20.dp)
                    ) {
                        Text(
                            text = "Ver notícia completa",
                            fontSize = 12.sp,
                        )
                    }
                }
            }
        }
    }
}

//@Preview
//@Composable
//fun NewsSliderPreview() {
//    TsukiPlayTheme() {
//        NewsSliderComponent()
//    }
//}