package com.example.tddapp.presentation.playlistdetails

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tddapp.domain.usecase.GetPlaylistDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class PlaylistDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getPlaylistDetailsUseCase: GetPlaylistDetailsUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState = _uiState.asStateFlow()
    private val playlistId = savedStateHandle.get<Int>("playlistId")

    fun loadPlaylistDetails() {
        if (playlistId == null) {
            _uiState.value = UiState.Error(IllegalArgumentException("playlistId is required"))
            return
        }

        viewModelScope.launch {
            getPlaylistDetailsUseCase.invoke(playlistId).onSuccess { playlistDetails ->
                _uiState.value = UiState.Success(playlistDetails)
            }.onFailure { exception ->
                _uiState.value = UiState.Error(exception)
            }
        }
    }
}
