package com.example.tddapp.data

import com.example.tddapp.data.dto.PlaylistDto
import com.example.tddapp.domain.entity.PlaylistDetail
import retrofit2.http.GET
import retrofit2.http.Path

interface PlaylistApi {
    @GET("playlists")
    suspend fun fetchPlaylists(): List<PlaylistDto>

    @GET("playlist-details/{id}")
    suspend fun fetchPlaylistDetails(
        @Path("id") playlistId: Int,
    ): PlaylistDetail
}
