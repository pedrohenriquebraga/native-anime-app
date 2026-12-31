package com.flowapps.tsukiplay.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Pagination(
    @SerialName("last_visible_page")
    val lastVisiblePage: Int,

    @SerialName("has_next_page")
    val hasNextPage: Boolean
)

@Serializable
data class AnimesResponse(
    val pagination: Pagination,
    val data: List<AnimeItem>
)

@Serializable
data class AnimesSearchResponse(
    val pagination: Pagination,
    val data: List<AnimeItem>?
)

@Serializable
data class AnimeResponse(
    val data: AnimeItem
)

@Serializable
data class RecommendationsResponse(
    val pagination: Pagination,
    val data: List<AnimeRecommendationItem>
)

@Serializable
data class AnimeItem(
    @SerialName("mal_id")
    val id: Int,
    val titles: List<Title>,
    val title: String,
    @SerialName("title_english")
    val titleEnglish: String?,
    @SerialName("title_japanese")
    val titleJapanese: String?,
    @SerialName("title_synonyms")
    val titleSynonyms: List<String>?,
    val genres: List<AnimeGenre>? = null,
    val url: String,
    val images: AnimeImage,
    val type: String,
    val episodes: Int?,
    val year: Int?,
    val duration: String,
    val rating: String,
    val subtitle: String? = null,
    var synopsis: String? = null,
    val score: Double? = null,
    val trailer: TrailerData?
)

@Serializable
data class TrailerData(
    @SerialName("youtube_id")
    val youtubeId: String?
)

@Serializable
data class AnimeRecommendationItem(
    @SerialName("mal_id")
    val id: String,
    val entry: List<AnimeEntry>,
    val content: String,
    val date: String,
)

@Serializable
data class AnimeEntry(
    @SerialName("mal_id")
    val id: Int,
    val url: String,
    val images: AnimeImage,
    val title: String,
)

fun AnimeEntry.toAnimeItem(): AnimeItem {
    return AnimeItem(
        id = this.id,
        titles = emptyList(),
        title = this.title,
        titleEnglish = null,
        titleJapanese = null,
        titleSynonyms = null,
        url = this.url,
        images = this.images,
        type = "",
        episodes = null,
        year = null,
        duration = "",
        rating = "",
        subtitle = null,
        trailer = null
    )
}

@Serializable
data class AnimeImage(
    val jpg: ImageFormat,
    val webp: ImageFormat
)

@Serializable
data class ImageFormat(
    @SerialName("image_url")
    val url: String,

    @SerialName("small_image_url")
    val smallImageUrl: String,

    @SerialName("large_image_url")
    val largeImageUrl: String,
)

@Serializable
data class Title(
    val type: String,
    val title: String
)