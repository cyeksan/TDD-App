package com.example.tddapp.presentation.playlists

import com.example.tddapp.MainDispatcherRule
import com.example.tddapp.domain.entity.Playlist
import com.example.tddapp.domain.entity.PlaylistCategory
import com.example.tddapp.domain.usecase.GetPlaylistsUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class PlaylistsViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val getPlaylistsUseCase: GetPlaylistsUseCase = mock()
    private val expectedPlaylists = listOf(
        Playlist(
            id = 1,
            name = "Hard Rock Cafe",
            category = PlaylistCategory.ROCK,
        )
    )
    private lateinit var viewModel: PlaylistsViewModel

    @Test
    fun `initial uiState is Loading before playlists are requested`() {
        createViewModel(Result.success(expectedPlaylists))
        assertEquals(UiState.Loading, viewModel.uiState.value)
    }

    @Test
    fun `loadPlaylists sets uiState to Success when playlists are loaded`() = runTest {
        createViewModel(Result.success(expectedPlaylists))
        viewModel.loadPlaylists()

        assertEquals(UiState.Success(expectedPlaylists), viewModel.uiState.value)
    }

    @Test
    fun `loadPlaylists sets uiState to Error when playlists loading fails`() = runTest {
        val exception = Throwable("Something went wrong")
        createViewModel(Result.failure(exception))
        viewModel.loadPlaylists()

        assertEquals(UiState.Error(exception), viewModel.uiState.value)
    }

    private fun createViewModel(
        result: Result<List<Playlist>>,
    ) {
        whenever(getPlaylistsUseCase()).thenReturn(flowOf(result))
        viewModel = PlaylistsViewModel(getPlaylistsUseCase)
    }
}
