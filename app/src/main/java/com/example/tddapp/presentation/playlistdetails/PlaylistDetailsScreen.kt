package com.example.tddapp.presentation.playlistdetails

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaylistDetailsScreenRoute(
    viewModel: PlaylistDetailsViewModel = hiltViewModel(),
) {
    LaunchedEffect(Unit) {
        viewModel.loadPlaylistDetails()
    }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    PlaylistDetailsScreen(
        uiState = uiState
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaylistDetailsScreen(
    uiState: UiState,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    when (uiState) {
                        is UiState.Success -> {
                            Text(text = uiState.playlistDetail.name)
                        }

                        is UiState.Error -> {
                            Text(text = "Error")
                        }

                        is UiState.Loading -> {
                            CircularProgressIndicator(
                                modifier = Modifier.testTag("titleLoader")
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
        ) {
            when (uiState) {
                is UiState.Success -> {
                    Text(text = uiState.playlistDetail.details)
                }

                is UiState.Error -> {
                    Text(text = "Couldn't get playlist details")
                }

                is UiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.testTag("loader")
                    )
                }
            }
        }
    }
}
