package com.flowapps.tsukiplay.data.models

import kotlinx.serialization.Serializable

@Serializable
data class FavoriteItem(
    val id: Int,
    val title: String,
    val episodes: Int?,
    val year: Int?,
    val imageUrl: String? = null
)

@Serializable
data class Favorites(
    val data: List<FavoriteItem> = emptyList()
)
