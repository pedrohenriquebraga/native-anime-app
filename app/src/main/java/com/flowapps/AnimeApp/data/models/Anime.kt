package com.flowapps.AnimeApp.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Pagination(
    @SerialName("last_visible_page")
    val lastVisiblePage: Int = 0,

    @SerialName("has_next_page")
    val hasNextPage: Boolean = false
)

@Serializable
data class AnimesResponse(
    val pagination: Pagination = Pagination(),
    val data: List<AnimeItem> = emptyList()
)

@Serializable
data class AnimesSeasonNowResponse(
    val pagination: Pagination = Pagination(),
    val data: List<AnimeItem>? = emptyList()
)

@Serializable
data class AnimesSearchResponse(
    val pagination: Pagination = Pagination(),
    val data: List<AnimeItem>? = emptyList()
)

@Serializable
data class AnimeResponse(
    val data: AnimeItem = AnimeItem()
)

@Serializable
data class RecommendationsResponse(
    val pagination: Pagination = Pagination(),
    val data: List<AnimeRecommendationItem> = emptyList()
)

@Serializable
data class AnimeItem(
    @SerialName("mal_id")
    val id: Int = 0,
    val titles: List<Title> = emptyList(),
    val title: String = "",
    @SerialName("title_english")
    val titleEnglish: String? = null,
    @SerialName("title_japanese")
    val titleJapanese: String? = null,
    @SerialName("title_synonyms")
    val titleSynonyms: List<String>? = null,
    val genres: List<AnimeGenre>? = null,
    val url: String = "",
    val images: AnimeImage = AnimeImage(),
    val type: String = "",
    val episodes: Int? = null,
    val year: Int? = null,
    val duration: String = "",
    val rating: String = "",
    val subtitle: String? = null,
    var synopsis: String? = null,
    val score: Double? = null,
    val trailer: TrailerData? = null
)

@Serializable
data class TrailerData(
    @SerialName("youtube_id")
    val youtubeId: String? = null
)

@Serializable
data class AnimeRecommendationItem(
    @SerialName("mal_id")
    val id: String = "",
    val entry: List<AnimeEntry> = emptyList(),
    val content: String = "",
    val date: String = "",
)

@Serializable
data class AnimeEntry(
    @SerialName("mal_id")
    val id: Int = 0,
    val url: String = "",
    val images: AnimeImage = AnimeImage(),
    val title: String = "",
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
    val jpg: ImageFormat = ImageFormat(),
    val webp: ImageFormat = ImageFormat()
)

@Serializable
data class ImageFormat(
    @SerialName("image_url")
    val url: String = "",

    @SerialName("small_image_url")
    val smallImageUrl: String = "",

    @SerialName("large_image_url")
    val largeImageUrl: String = "",
)

@Serializable
data class Title(
    val type: String = "",
    val title: String = ""
)
