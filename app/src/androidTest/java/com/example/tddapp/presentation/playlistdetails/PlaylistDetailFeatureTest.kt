package com.example.tddapp.presentation.playlistdetails

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.tddapp.domain.entity.PlaylistDetail
import com.example.tddapp.ui.theme.TDDAppTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PlaylistDetailFeatureTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val playlistDetail = PlaylistDetail(
        id = 1,
        name = "Hard Rock Cafe",
        details = "This is a playlist detail",
    )

    @Test
    fun playlistDetailScreen_displaysLoadingUi_whenLoading() {
        setPlaylistDetailContent(uiState = UiState.Loading)
        assertLoadingStateIsDisplayed()
    }

    @Test
    fun playlistDetailScreen_displaysSuccessUi_whenSuccess() {
        setPlaylistDetailContent(uiState = UiState.Success(playlistDetail))
        assertSuccessStateIsDisplayed()
    }

    @Test
    fun playlistDetailScreen_displaysErrorUi_whenError() {
        setPlaylistDetailContent(uiState = UiState.Error(Throwable("Something went wrong")))
        assertErrorStateIsDisplayed()
    }

    @Test
    fun playlistDetailScreen_hidesErrorUi_whenSuccess() {
        val uiState = setPlaylistDetailContent(uiState = UiState.Error(Throwable("Something went wrong")))
        assertErrorStateIsDisplayed()

        composeRule.runOnIdle {
            uiState.value = UiState.Success(playlistDetail)
        }

        assertErrorStateIsNotDisplayed()
    }

    @Test
    fun playlistDetailScreen_hidesLoadingUi_whenSuccess() {
        val uiState = setPlaylistDetailContent(uiState = UiState.Loading)
        assertLoadingStateIsDisplayed()

        composeRule.runOnIdle {
            uiState.value = UiState.Success(playlistDetail)
        }

        assertLoadingStateIsNotDisplayed()
    }

    private fun assertLoadingStateIsDisplayed() {
        composeRule.onNodeWithTag("titleLoader").assertIsDisplayed()
        composeRule.onNodeWithTag("loader").assertIsDisplayed()
    }

    private fun assertSuccessStateIsDisplayed() {
        composeRule
            .onNodeWithText("Hard Rock Cafe")
            .assertIsDisplayed()

        composeRule
            .onNodeWithText("This is a playlist detail")
            .assertIsDisplayed()
    }

    private fun assertErrorStateIsDisplayed() {
        composeRule
            .onNodeWithText("Error")
            .assertIsDisplayed()

        composeRule
            .onNodeWithText("Couldn't get playlist details")
            .assertIsDisplayed()
    }

    private fun assertErrorStateIsNotDisplayed() {
        composeRule
            .onNodeWithText("Error")
            .assertIsNotDisplayed()

        composeRule
            .onNodeWithText("Couldn't get playlist details")
            .assertIsNotDisplayed()
    }

    private fun assertLoadingStateIsNotDisplayed() {
        composeRule.onNodeWithTag("titleLoader").assertIsNotDisplayed()
        composeRule.onNodeWithTag("loader").assertIsNotDisplayed()
    }

    private fun setPlaylistDetailContent(
        uiState: UiState,
    ): MutableState<UiState> {
        val state = mutableStateOf(uiState)
        composeRule.setContent {
            TDDAppTheme {
                PlaylistDetailsScreen(
                    uiState = state.value,
                )
            }
        }
        return state
    }
}
