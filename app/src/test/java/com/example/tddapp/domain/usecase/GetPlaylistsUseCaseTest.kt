package com.example.tddapp.domain.usecase

import com.example.tddapp.domain.entity.Playlist
import com.example.tddapp.domain.entity.PlaylistCategory
import com.example.tddapp.domain.repository.PlaylistRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class GetPlaylistsUseCaseTest {
    private val repository = mock<PlaylistRepository>()
    private val useCase = GetPlaylistsUseCase(repository)

    @Test
    fun `invoke returns playlists from repository`() = runTest {
        val playlists = listOf(
            Playlist(
                id = 1,
                name = "Hard Rock Cafe",
                category = PlaylistCategory.ROCK
            )
        )
        whenever(repository.getPlaylists()).thenReturn(flowOf(Result.success(playlists)))

        val result = useCase().first()

        verify(repository, times(1)).getPlaylists()
        assertEquals(Result.success(playlists), result)
    }
}
