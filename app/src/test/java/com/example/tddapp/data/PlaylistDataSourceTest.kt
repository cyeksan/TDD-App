package com.example.tddapp.data

import com.example.tddapp.data.dto.PlaylistDto
import com.example.tddapp.data.service.PlaylistDataSourceImpl
import com.example.tddapp.domain.entity.PlaylistDetail
import com.example.tddapp.domain.service.PlaylistDataSource
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class PlaylistDataSourceTest {
    private val api = mock<PlaylistApi>()
    private lateinit var dataSource: PlaylistDataSource
    private val expectedPlaylists = listOf(
        PlaylistDto(
            id = 1,
            name = "Hard Rock Cafe",
            category = "rock",
        ),
    )
    private val expectedPlaylistDetails = PlaylistDetail(
        id = 1,
        name = "Hard Rock Cafe",
        details = "This is a playlist detail",
    )

    @Before
    fun setup() {
        dataSource = PlaylistDataSourceImpl(api)
    }

    @Test
    fun `getPlaylists calls the api and returns the list of playlists`() = runTest {
        whenever(api.fetchPlaylists()).thenReturn(expectedPlaylists)
        val result = dataSource.getPlaylists().first()
        verify(api, times(1)).fetchPlaylists()
        assertEquals(expectedPlaylists, result)
    }

    @Test
    fun `getPlaylists returns failure when network fails`() = runTest {
        val exception = RuntimeException("Network error")
        whenever(api.fetchPlaylists()).thenThrow(exception)
        val result = runCatching {
            dataSource.getPlaylists().first()
        }
        verify(api, times(1)).fetchPlaylists()
        assertEquals(exception, result.exceptionOrNull())
    }

    @Test
    fun `getPlaylistDetails calls the api and returns the playlist details`() = runTest {
        whenever(api.fetchPlaylistDetails(1)).thenReturn(expectedPlaylistDetails)
        val result = dataSource.getPlaylistDetails(1)
        verify(api, times(1)).fetchPlaylistDetails(1)
        assertEquals(Result.success(expectedPlaylistDetails), result)
    }

    @Test
    fun `getPlaylistDetails returns failure when network fails`() = runTest {
        val exception = RuntimeException("Network error")
        whenever(api.fetchPlaylistDetails(1)).thenThrow(exception)
        val result = dataSource.getPlaylistDetails(1)
        verify(api, times(1)).fetchPlaylistDetails(1)
        assertEquals(exception, result.exceptionOrNull())
    }
}
