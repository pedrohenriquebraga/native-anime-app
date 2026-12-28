package com.flowapps.tsukiplay.models

data class AnimeItem(
    val mal_id: String,
    val title: Title,
    val images: List<Image>
)

data class Image(
    val jpg: String,
    val webp: String
)

data class Title(
    val type: String,
    val title: String
)