package com.example.tddapp.domain.service

import com.example.tddapp.data.dto.PlaylistDto
import com.example.tddapp.domain.entity.PlaylistDetail
import kotlinx.coroutines.flow.Flow

interface PlaylistDataSource {
    fun getPlaylists(): Flow<List<PlaylistDto>>
    suspend fun getPlaylistDetails(playlistId: Int): Result<PlaylistDetail>
}