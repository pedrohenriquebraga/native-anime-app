package com.flowapps.tsukiplay.data.models

data class FavoriteItem(
    val id: Int,
    val title: String,
    val episodes: Int,
    val year: Int
)

data class Favorites(
    val data: List<FavoriteItem>
)