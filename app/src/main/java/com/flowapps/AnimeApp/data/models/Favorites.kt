package com.flowapps.AnimeApp.data.models

import kotlinx.serialization.Serializable

@Serializable
data class Favorites(
    val data: List<AnimeItem> = emptyList()
)
