package com.ibnu.opentune.data.remote

import com.ibnu.opentune.BuildConfig
import com.ibnu.opentune.data.model.Track
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

class MusicRepository {
    private val json = Json {
        ignoreUnknownKeys = true
        explicitNulls = false
    }

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()

    private val api: JamendoApi = Retrofit.Builder()
        .baseUrl("https://api.jamendo.com/")
        .client(client)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(JamendoApi::class.java)

    suspend fun searchTracks(query: String): Result<List<Track>> {
        val clientId = BuildConfig.JAMENDO_CLIENT_ID
        if (clientId.isBlank()) {
            return Result.success(emptyList())
        }

        return runCatching {
            api.searchTracks(clientId = clientId, query = query).results
        }
    }
}
