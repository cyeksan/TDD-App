package com.example.tddapp.data.service

import com.example.tddapp.data.PlaylistApi
import com.example.tddapp.data.dto.PlaylistDto
import com.example.tddapp.domain.entity.PlaylistDetail
import com.example.tddapp.domain.service.PlaylistDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class PlaylistDataSourceImpl @Inject constructor(
    private val api: PlaylistApi,
) : PlaylistDataSource {
    override fun getPlaylists(): Flow<List<PlaylistDto>> = flow {
        emit(api.fetchPlaylists())
    }

    override suspend fun getPlaylistDetails(playlistId: Int): Result<PlaylistDetail> = runCatching {
        api.fetchPlaylistDetails(playlistId)
    }
}
