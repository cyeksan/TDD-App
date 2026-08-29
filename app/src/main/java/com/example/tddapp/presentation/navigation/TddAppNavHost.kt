package com.example.tddapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.tddapp.presentation.playlistdetails.PlaylistDetailsScreenRoute
import com.example.tddapp.presentation.playlists.PlaylistsScreenRoute

@Composable
fun TddAppNavHost(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = "playlists",
    ) {
        composable("playlists") {
            val navigator = remember(navController) {
                playlistNavigator(navController)
            }

            PlaylistsScreenRoute(
                onPlaylistClick = navigator::navigateToPlaylistDetails,
            )
        }
        composable(
            route = "playlistDetails/{playlistId}",
            arguments = listOf(
                navArgument("playlistId") {
                    type = NavType.IntType
                },
            ),
        ) {
            PlaylistDetailsScreenRoute()
        }
    }
}
