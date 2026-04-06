package com.example.androidproject.data.network

import com.example.androidproject.data.MetObject
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MetApiService {
    @GET("search")
    suspend fun searchArtworks(
        @Query("q") query: String,
        @Query("hasImages") hasImages: Boolean = true
    ): SearchResponse

    @GET("objects/{objectID}")
    suspend fun getArtworkById(
        @Path("objectID") objectId: Int
    ): MetObject
}