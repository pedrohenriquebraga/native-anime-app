package com.flowapps.tsukiplay.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AnimeGenresResponse(
    val data: List<AnimeGenre>
)

@Serializable
data class AnimeGenre(
    @SerialName("mal_id")
    val id: Int,
    var name: String,
    val url: String,
    val count: Int? = null
)