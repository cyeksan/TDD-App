package com.example.tddapp.presentation.playlistdetails

import androidx.lifecycle.SavedStateHandle
import com.example.tddapp.MainDispatcherRule
import com.example.tddapp.domain.entity.PlaylistDetail
import com.example.tddapp.domain.usecase.GetPlaylistDetailsUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class PlaylistDetailsViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val getPlaylistDetailsUseCase = mock<GetPlaylistDetailsUseCase>()
    private val savedStateHandle = mock<SavedStateHandle>()
    private lateinit var viewModel: PlaylistDetailsViewModel
    private val expectedPlaylistDetails = PlaylistDetail(
        id = 1,
        name = "Hard Rock Cafe",
        details = "This is a playlist detail",
    )

    @Test
    fun `initial uiState is Loading before playlist details are requested`() {
        createViewModel(Result.success(expectedPlaylistDetails))
        assertEquals(UiState.Loading, viewModel.uiState.value)
    }

    @Test
    fun `loadPlaylistDetails sets uiState to Success when playlist details are loaded`() = runTest {
        createViewModel(Result.success(expectedPlaylistDetails))
        viewModel.loadPlaylistDetails()
        assertEquals(UiState.Success(expectedPlaylistDetails), viewModel.uiState.value)
    }

    @Test
    fun `loadPlaylistDetails requests playlist details for navigation playlist id`() = runTest {
        val playlistId = 42
        createViewModel(
            result = Result.success(expectedPlaylistDetails.copy(id = playlistId)),
            playlistId = playlistId,
        )

        viewModel.loadPlaylistDetails()

        verify(getPlaylistDetailsUseCase).invoke(playlistId)
    }

    @Test
    fun `loadPlaylistDetails sets uiState to Error when playlist details loading fails`() = runTest {
        val exception = Throwable("Something went wrong")
        createViewModel(Result.failure(exception))
        viewModel.loadPlaylistDetails()
        assertEquals(UiState.Error(exception), viewModel.uiState.value)
    }

    @Test
    fun `loadPlaylistDetails sets uiState to Error when playlist id is missing`() = runTest {
        createViewModel(result = null, playlistId = null)

        viewModel.loadPlaylistDetails()

        val uiState = viewModel.uiState.value
        assertTrue(uiState is UiState.Error)
        assertTrue((uiState as UiState.Error).exception is IllegalArgumentException)
    }

    private fun createViewModel(
        result: Result<PlaylistDetail>?,
        playlistId: Int? = 1,
    ) = runTest {
        playlistId?.let {
            whenever(getPlaylistDetailsUseCase(it)).thenReturn(result)
        }
        whenever(savedStateHandle.get<Int>("playlistId")).thenReturn(playlistId)
        viewModel = PlaylistDetailsViewModel(
            savedStateHandle,
            getPlaylistDetailsUseCase,
        )
    }
}
