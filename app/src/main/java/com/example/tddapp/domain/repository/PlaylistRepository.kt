package com.example.tddapp.domain.repository

import com.example.tddapp.domain.entity.Playlist
import com.example.tddapp.domain.entity.PlaylistDetail
import kotlinx.coroutines.flow.Flow

interface PlaylistRepository {
    fun getPlaylists(): Flow<Result<List<Playlist>>>
    suspend fun getPlaylistDetails(playlistId: Int): Result<PlaylistDetail>
}