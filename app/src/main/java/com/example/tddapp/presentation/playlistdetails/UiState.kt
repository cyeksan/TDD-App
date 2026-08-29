package com.example.tddapp.presentation.playlistdetails

import com.example.tddapp.domain.entity.PlaylistDetail


sealed class UiState {
    data class Success(val playlistDetail: PlaylistDetail) : UiState()
    data class Error(val exception: Throwable) : UiState()
    object Loading : UiState()
}