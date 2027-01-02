package com.flowapps.AnimeApp.data.remote

import com.flowapps.AnimeApp.data.models.AnimeGenresResponse
import com.flowapps.AnimeApp.data.models.AnimeResponse
import com.flowapps.AnimeApp.data.models.AnimesResponse
import com.flowapps.AnimeApp.data.models.AnimesSearchResponse
import com.flowapps.AnimeApp.data.models.AnimesSeasonNowResponse
import com.flowapps.AnimeApp.data.models.NewsResponse
import com.flowapps.AnimeApp.data.models.RecommendationsResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface AnimeApiService {

    @GET("/anime")
    suspend fun searchAnimesByQueryOrGenre(
        @Query("q") q: String? = null,
        @Query("genres") genre: Int? = null,
        @Query("limit") limit: Int = 50,
    ): AnimesSearchResponse

    @GET("top/anime")
    suspend fun getTopAnimes(
        @Query("sfw") sfw: String = "false",
        @Query("limit") limit: Int = 20
    ): AnimesResponse

    @GET("recommendations/anime")
    suspend fun getRecommendationsAnimes(
        @Query("sfw") sfw: String = "false",
        @Query("limit") limit: Int = 20
    ): RecommendationsResponse

    @GET("anime/{id}/full")
    suspend fun getAnimeById(
        @Path("id") id: Int
    ): AnimeResponse

    @GET("anime/{id}/news")
    suspend fun getAnimeNewsById(
        @Path("id") id: Int
    ): NewsResponse

    @GET("/genres/anime")
    suspend fun getAnimeGenres(
        @Query("sfw") sfw: String = "false",
    ): AnimeGenresResponse

    @GET("/news")
    suspend fun getNews(
        @Query("limit") limit: Int = 20
    ): NewsResponse

    @GET("/seasons/now")
    suspend fun getAnimeSeasonsNow(
        @Query("sfw") sfw: String = "false"
    ): AnimesSeasonNowResponse
}