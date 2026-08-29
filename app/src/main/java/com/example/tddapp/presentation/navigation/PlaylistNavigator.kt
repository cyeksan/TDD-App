package com.example.tddapp.presentation.navigation

import androidx.navigation.NavHostController
import com.example.tddapp.domain.entity.Playlist

interface PlaylistNavigator {
    fun navigateToPlaylistDetails(playlist: Playlist)
}

fun playlistNavigator(navController: NavHostController): PlaylistNavigator {
    return PlaylistNavigatorImpl(navController)
}
