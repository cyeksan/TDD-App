package com.example.tddapp.presentation.playlists

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasAnyDescendant
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.tddapp.R
import com.example.tddapp.domain.entity.Playlist
import com.example.tddapp.domain.entity.PlaylistCategory
import com.example.tddapp.presentation.navigation.PlaylistNavigator
import com.example.tddapp.ui.theme.TDDAppTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify

@RunWith(AndroidJUnit4::class)
class PlaylistsFeatureTest {
    @get:Rule
    val composeRule = createComposeRule()

    private val playlists = listOf(
        Playlist(1, "Hard Rock Cafe", PlaylistCategory.ROCK),
        Playlist(2, "Chilled House", PlaylistCategory.HOUSE),
        Playlist(3, "US TOP 40 HITS", PlaylistCategory.MIXED),
        Playlist(4, "90's Rock", PlaylistCategory.ROCK),
        Playlist(5, "Purple Jazz", PlaylistCategory.JAZZ),
        Playlist(6, "90's flashback", PlaylistCategory.POP),
        Playlist(7, "Machine Funk", PlaylistCategory.ELECTRO),
        Playlist(8, "Let's Groove", PlaylistCategory.MIXED),
        Playlist(9, "Feel The Beat", PlaylistCategory.ELECTRO),
        Playlist(10, "Best Songs 2020", PlaylistCategory.MIXED),
    )

    @Test
    fun playlistsScreen_isDisplayedOnLaunch() {
        setPlaylistContent(UiState.Loading)

        composeRule
            .onNodeWithText("Playlists")
            .assertIsDisplayed()
    }

    @Test
    fun playlistScreen_displaysLoader_whenLoading() {
        setPlaylistContent(UiState.Loading)

        composeRule.onNodeWithTag("loader")
            .assertIsDisplayed()
    }

    @Test
    fun playlistsScreen_displaysListOfPlaylists_whenSuccess() {
        setPlaylistContent(UiState.Success(playlists))

        composeRule
            .onNodeWithTag("playlist_item_1", useUnmergedTree = true)
            .assertIsDisplayed()

        composeRule
            .onNodeWithTag("playlists_list", useUnmergedTree = true)
            .performScrollToNode(hasTestTag("playlist_item_10"))

        composeRule
            .onNodeWithTag("playlist_item_10", useUnmergedTree = true)
            .assertIsDisplayed()
    }

    @Test
    fun playlistsScreen_displaysFirstPlaylist_whenSuccess() {
        setPlaylistContent(UiState.Success(playlists))

        composeRule
            .onNode(
                hasTestTag("playlist_item_1") and
                    hasAnyDescendant(hasText("Hard Rock Cafe")) and
                    hasAnyDescendant(hasText("rock")) and
                    hasAnyDescendant(
                        SemanticsMatcher.Companion.expectValue(
                            PlaylistIconResKey,
                            R.drawable.ic_rock,
                        ),
                    ),
                useUnmergedTree = true,
            )
            .assertExists()
    }

    @Test
    fun playlistScreen_displaysRockImageForRockItems_whenSuccess() {
        setPlaylistContent(uiState = UiState.Success(playlists))

        composeRule
            .onAllNodes(
                SemanticsMatcher.Companion.expectValue(PlaylistItemKey, true) and
                    hasAnyDescendant(hasText("rock")) and
                    hasAnyDescendant(
                        SemanticsMatcher.expectValue(
                            PlaylistIconResKey,
                            R.drawable.ic_rock,
                        ),
                    ),
                useUnmergedTree = true,
            )
            .assertCountEquals(2)
    }

    @Test
    fun playlistScreen_displaysError_whenError() {
        setPlaylistContent(uiState = UiState.Error(Throwable("Something went wrong")))

        composeRule
            .onNodeWithText("Could not load playlists")
            .assertIsDisplayed()
    }

    @Test
    fun playlistsScreen_hidesError_whenSuccess() {
        val uiState = setPlaylistContent(uiState = UiState.Error(Throwable("Something went wrong")))

        composeRule
            .onNodeWithText("Could not load playlists")
            .assertIsDisplayed()

        composeRule.runOnIdle {
            uiState.value = UiState.Success(playlists)
        }

        composeRule
            .onNodeWithText("Could not load playlists")
            .assertDoesNotExist()
    }

    @Test
    fun playlistsScreen_hidesLoading_whenSuccess() {
        val uiState = setPlaylistContent(uiState = UiState.Loading)

        composeRule.onNodeWithTag("loader")
            .assertIsDisplayed()

        composeRule.runOnIdle {
            uiState.value = UiState.Success(playlists)
        }

        composeRule.onNodeWithTag("loader").assertDoesNotExist()
    }

    @Test
    fun playlistClick_requestsPlaylistDetailsNavigation() {
        val navigator: PlaylistNavigator = mock()

        setPlaylistContent(
            uiState = UiState.Success(playlists),
            onPlaylistClick = navigator::navigateToPlaylistDetails
        )

        composeRule
            .onNodeWithTag("playlist_item_1", useUnmergedTree = true)
            .performClick()

        verify(navigator).navigateToPlaylistDetails(playlists[0])
    }

    private fun setPlaylistContent(
        uiState: UiState,
        onPlaylistClick: (Playlist) -> Unit = {},
    ): MutableState<UiState> {
        val state = mutableStateOf(uiState)
        composeRule.setContent {
            TDDAppTheme {
                PlaylistsScreen(
                    uiState = state.value,
                    onPlaylistClick = onPlaylistClick,
                )
            }
        }
        return state
    }
}
