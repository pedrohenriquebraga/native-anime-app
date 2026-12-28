package com.flowapps.tsukiplay.data.remote

import com.flowapps.tsukiplay.data.models.AnimeResponse
import com.flowapps.tsukiplay.data.models.AnimesResponse
import com.flowapps.tsukiplay.data.models.RecommendationsResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface AnimeApiService {
    @GET("top/anime")
    suspend fun getTopAnimes(
        @Query("limit") limit: Int = 20
    ): AnimesResponse

    @GET("recommendations/anime")
    suspend fun getRecommendationsAnimes(
        @Query("limit") limit: Int = 20
    ): RecommendationsResponse

    @GET("anime/{id}")
    suspend fun getAnimeById(
        @Path("id") id: Int
    ): AnimeResponse
}