package com.example.tddapp.domain.usecase

import com.example.tddapp.domain.entity.PlaylistDetail
import com.example.tddapp.domain.repository.PlaylistRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class GetPlaylistDetailsUseCaseTest {
    private val repository = mock<PlaylistRepository>()
    private val useCase = GetPlaylistDetailsUseCase(repository)

    @Test
    fun `invoke returns playlist details from repository`() = runTest {
        val playlistDetails = PlaylistDetail(
            id = 1,
            name = "Hard Rock Cafe",
            details = "This is a playlist detail"
        )
        whenever(repository.getPlaylistDetails(1)).thenReturn(Result.success(playlistDetails))

        val result = useCase(1)

        verify(repository, times(1)).getPlaylistDetails(1)
        assertEquals(Result.success(playlistDetails), result)
    }
}
