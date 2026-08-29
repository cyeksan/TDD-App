package com.example.tddapp.data

import com.example.tddapp.data.dto.PlaylistDto
import com.example.tddapp.data.mapper.PlaylistMapper
import com.example.tddapp.data.repository.PlaylistRepositoryImpl
import com.example.tddapp.domain.entity.Playlist
import com.example.tddapp.domain.entity.PlaylistCategory
import com.example.tddapp.domain.entity.PlaylistDetail
import com.example.tddapp.domain.repository.PlaylistRepository
import com.example.tddapp.domain.service.PlaylistDataSource
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.times
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@Suppress("UnusedFlow")
class PlaylistRepositoryTest {
    private val service = mock<PlaylistDataSource>()
    private lateinit var repository: PlaylistRepository
    private val expectedPlaylistsDto = listOf(
        PlaylistDto(
            id = 1,
            name = "Hard Rock Cafe",
            category = "rock",
        ),
    )

    private val expectedPlaylists = listOf(
        Playlist(
            id = 1,
            name = "Hard Rock Cafe",
            category = PlaylistCategory.ROCK,
        ),
    )

    private val expectedPlaylistDetails = PlaylistDetail(
        id = 1,
        name = "Hard Rock Cafe",
        details = "This is a playlist detail",
    )

    private val mapper = mock<PlaylistMapper>()

    @Before
    fun setup() {
        whenever(mapper.map(expectedPlaylistsDto)).thenReturn(expectedPlaylists)
        repository = PlaylistRepositoryImpl(service, mapper)
    }

    @Test
    fun `getPlaylists calls the service and returns success`() = runTest {
        whenever(service.getPlaylists()).thenReturn(flowOf(expectedPlaylistsDto))

        val result = repository.getPlaylists().first()

        verify(service, times(1)).getPlaylists()
        assertEquals(Result.success(expectedPlaylists), result)
    }

    @Test
    fun `getPlaylists returns failure when service fails`() = runTest {
        val exception = Throwable("Something went wrong")
        whenever(service.getPlaylists()).thenReturn(
            flow {
                throw exception
            }
        )

        val result = repository.getPlaylists().first()

        verify(service, times(1)).getPlaylists()
        assertEquals(Result.failure<List<Playlist>>(exception), result)
    }

    @Test
    fun `getPlaylistDetails calls the service and returns success`() = runTest {
        whenever(service.getPlaylistDetails(1)).thenReturn(Result.success(expectedPlaylistDetails))
        val result = repository.getPlaylistDetails(1)
        verify(service, times(1)).getPlaylistDetails(1)
        assertEquals(Result.success(expectedPlaylistDetails), result)
    }

    @Test
    fun `getPlaylistDetails returns failure when service fails`() = runTest {
        val exception = Throwable("Something went wrong")
        whenever(service.getPlaylistDetails(1)).thenReturn(Result.failure(exception))
        val result = repository.getPlaylistDetails(1)
        verify(service, times(1)).getPlaylistDetails(1)
        assertEquals(Result.failure<PlaylistDetail>(exception), result)
    }
}
