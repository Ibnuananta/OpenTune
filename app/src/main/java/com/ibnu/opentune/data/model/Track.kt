package com.ibnu.opentune.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Track(
    val id: String,
    val name: String,
    @SerialName("artist_name") val artistName: String,
    @SerialName("album_name") val albumName: String? = null,
    @SerialName("album_image") val albumImage: String? = null,
    val audio: String? = null,
    val duration: Int? = null
)

@Serializable
data class JamendoTrackResponse(
    val results: List<Track> = emptyList()
)
