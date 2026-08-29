package com.example.tddapp.presentation.playlists

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.tddapp.domain.entity.Playlist
import com.example.tddapp.domain.entity.PlaylistCategory
import com.example.tddapp.ui.theme.TDDAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaylistsScreenRoute(
    viewModel: PlaylistsViewModel = hiltViewModel(),
    onPlaylistClick: (Playlist) -> Unit,
) {
    LaunchedEffect(Unit) {
        viewModel.loadPlaylists()
    }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    PlaylistsScreen(uiState = uiState, onPlaylistClick = onPlaylistClick)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaylistsScreen(uiState: UiState, onPlaylistClick: (Playlist) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Playlists")
                }
            )
        }
    ) { innerPadding ->
        when (uiState) {
            is UiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.testTag("loader")
                    )
                }
            }

            is UiState.Success -> {
                val playlists = uiState.playlists
                Playlists(innerPadding, playlists, onPlaylistClick)
            }

            is UiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("Could not load playlists")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PlaylistsPreview() {
    TDDAppTheme {
        PlaylistsScreen(
            uiState = UiState.Success(
                listOf(
                    Playlist(1, "Hard Rock Cafe", PlaylistCategory.ROCK),
                    Playlist(2, "Chilled House", PlaylistCategory.HOUSE),
                    Playlist(3, "US TOP 40 HITS", PlaylistCategory.MIXED),
                ),
            ),
            onPlaylistClick = {},
        )
    }
}
