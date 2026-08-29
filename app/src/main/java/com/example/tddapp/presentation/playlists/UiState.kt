package com.example.tddapp.presentation.playlists

import com.example.tddapp.domain.entity.Playlist

sealed class UiState {
    data class Success(val playlists: List<Playlist>) : UiState()
    data class Error(val exception: Throwable) : UiState()
    object Loading : UiState()
}