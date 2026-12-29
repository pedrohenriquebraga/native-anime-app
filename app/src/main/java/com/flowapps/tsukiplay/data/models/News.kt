package com.flowapps.tsukiplay.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NewsPagination(
    @SerialName("last_visible_page")
    val lastVisiblePage: Int,
    @SerialName("has_next_page")
    val hasNextPage: Boolean,
)

@Serializable
data class NewsPaginationItems(
    val count: Int,
    val total: Int,
    @SerialName("per_page")
    val perPage: Int
)

@Serializable
data class NewsResponse(
    val pagination: NewsPagination,
    val data: List<NewsItem>
)

@Serializable
data class NewsItem(
    @SerialName("mal_id")
    val id: Int,
    val url: String,
    val title: String,
    val date: String,
    @SerialName("author_username")
    val author: String,
    @SerialName("author_url")
    val authorUrl: String,
    @SerialName("forum_url")
    val forumUrl: String,
    val images: NewsImages,
    val comments: Int,
    val excerpt: String,
)

@Serializable
data class NewsImages(
    val jpg: NewsImageFormat
)

@Serializable
data class NewsImageFormat(
    @SerialName("image_url")
    val url: String?
)
