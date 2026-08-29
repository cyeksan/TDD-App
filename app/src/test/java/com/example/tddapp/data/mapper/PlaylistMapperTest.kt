package com.example.tddapp.data.mapper

import com.example.tddapp.data.dto.PlaylistDto
import com.example.tddapp.domain.entity.PlaylistCategory
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class PlaylistMapperTest(
    private val category: String,
    private val expected: PlaylistCategory
) {
    private lateinit var mapper: PlaylistMapper
    private lateinit var playlistDto: PlaylistDto

    @Before
    fun setup() {
        playlistDto = PlaylistDto(
            id = 1,
            name = "name",
            category = category
        )
        mapper = PlaylistMapper()
    }

    @Test
    fun `dto maps to correct domain category`() {
        val playlist = mapper.map(playlists = listOf(playlistDto))
        assertEquals(expected, playlist.first().category)
    }

    @Test
    fun `dto maps to correct domain id`() {
        val playlist = mapper.map(playlists = listOf(playlistDto))
        assertEquals(1, playlist.first().id)
    }

    @Test
    fun `dto maps to correct domain name`() {
        val playlist = mapper.map(playlists = listOf(playlistDto))
        assertEquals("name", playlist.first().name)
    }

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{0} maps to {1}")
        fun data(): Collection<Array<Any>> {
            return listOf(
                arrayOf("rock", PlaylistCategory.ROCK),
                arrayOf("pop", PlaylistCategory.POP),
                arrayOf("jazz", PlaylistCategory.JAZZ),
                arrayOf("electro", PlaylistCategory.ELECTRO),
                arrayOf("house", PlaylistCategory.HOUSE),
                arrayOf("mixed", PlaylistCategory.MIXED),
                arrayOf("unknown", PlaylistCategory.MIXED),
            )
        }
    }
}
