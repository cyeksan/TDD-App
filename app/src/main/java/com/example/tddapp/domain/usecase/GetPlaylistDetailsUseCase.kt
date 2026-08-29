package com.example.tddapp.domain.usecase

import com.example.tddapp.domain.entity.PlaylistDetail
import com.example.tddapp.domain.repository.PlaylistRepository
import jakarta.inject.Inject

class GetPlaylistDetailsUseCase @Inject constructor(
    private val repository: PlaylistRepository,
) {
    suspend operator fun invoke(playlistId: Int): Result<PlaylistDetail> {
        return repository.getPlaylistDetails(playlistId)
    }
}
