package com.ibnu.opentune.data.remote

import com.ibnu.opentune.data.model.JamendoTrackResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface JamendoApi {
    @GET("v3.0/tracks/")
    suspend fun searchTracks(
        @Query("client_id") clientId: String,
        @Query("format") format: String = "json",
        @Query("limit") limit: Int = 20,
        @Query("include") include: String = "musicinfo",
        @Query("audioformat") audioFormat: String = "mp32",
        @Query("namesearch") query: String
    ): JamendoTrackResponse
}
