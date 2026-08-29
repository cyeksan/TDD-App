package com.example.tddapp.presentation.navigation

import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.navigation.NavType
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.compose.composable
import androidx.navigation.createGraph
import androidx.navigation.navArgument
import androidx.navigation.testing.TestNavHostController
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.tddapp.domain.entity.Playlist
import com.example.tddapp.domain.entity.PlaylistCategory
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PlaylistNavigationTest {
    @get:Rule
    val composeRule = createComposeRule()

    private lateinit var navController: TestNavHostController

    @Test
    fun navigateToPlaylistDetails_navigatesToPlaylistDetailsRoute() {
        setNavigationContent()

        composeRule.runOnIdle {
            val navigator = playlistNavigator(navController)

            navigator.navigateToPlaylistDetails(
                Playlist(1, "Hard Rock Cafe", PlaylistCategory.ROCK)
            )

            assertEquals(
                "playlistDetails/{playlistId}",
                navController.currentBackStackEntry?.destination?.route
            )
            assertEquals(
                1,
                navController.currentBackStackEntry?.arguments?.getInt("playlistId")
            )
        }
    }

    private fun setNavigationContent() {
        composeRule.setContent {
            navController = TestNavHostController(LocalContext.current).apply {
                navigatorProvider.addNavigator(ComposeNavigator())
                graph = createGraph(startDestination = "playlists") {
                    composable("playlists") {}
                    composable(
                        route = "playlistDetails/{playlistId}",
                        arguments = listOf(
                            navArgument("playlistId") { type = NavType.IntType }
                        )
                    ) {}
                }
            }
        }
    }
}
