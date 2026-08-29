package com.example.tddapp.data.repository

import com.example.tddapp.data.mapper.PlaylistMapper
import com.example.tddapp.domain.entity.Playlist
import com.example.tddapp.domain.entity.PlaylistDetail
import com.example.tddapp.domain.repository.PlaylistRepository
import com.example.tddapp.domain.service.PlaylistDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PlaylistRepositoryImpl @Inject constructor(
    private val service: PlaylistDataSource,
    private val mapper: PlaylistMapper,
) : PlaylistRepository {
    override fun getPlaylists(): Flow<Result<List<Playlist>>> {
        return service.getPlaylists()
            .map { playlists ->
                Result.success(mapper.map(playlists))
            }
            .catch { exception -> emit(Result.failure(exception)) }
    }

    override suspend fun getPlaylistDetails(playlistId: Int): Result<PlaylistDetail> {
        return service.getPlaylistDetails(playlistId)
    }
}
