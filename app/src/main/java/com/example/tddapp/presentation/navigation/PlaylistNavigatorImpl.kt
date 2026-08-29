package com.example.tddapp.presentation.navigation

import androidx.navigation.NavHostController
import com.example.tddapp.domain.entity.Playlist

class PlaylistNavigatorImpl(
    private val navController: NavHostController,
) : PlaylistNavigator {

    override fun navigateToPlaylistDetails(playlist: Playlist) {
        navController.navigate("playlistDetails/${playlist.id}")
    }
}
