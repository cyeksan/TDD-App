package com.example.tddapp.presentation.playlists

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tddapp.domain.usecase.GetPlaylistsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlaylistsViewModel @Inject constructor(
    private val getPlaylistsUseCase: GetPlaylistsUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    fun loadPlaylists() {
        viewModelScope.launch {
            getPlaylistsUseCase().collect { result ->
                result.onSuccess { playlists ->
                    _uiState.value = UiState.Success(playlists)
                }.onFailure { exception ->
                    _uiState.value = UiState.Error(exception)
                }
            }
        }
    }
}
