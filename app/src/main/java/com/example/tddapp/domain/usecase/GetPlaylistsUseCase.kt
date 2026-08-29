package com.example.tddapp.domain.usecase

import com.example.tddapp.domain.entity.Playlist
import com.example.tddapp.domain.repository.PlaylistRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPlaylistsUseCase @Inject constructor(
    private val repository: PlaylistRepository,
) {
    operator fun invoke(): Flow<Result<List<Playlist>>> {
        return repository.getPlaylists()
    }
}
