package com.example.tddapp.presentation.mapper

import com.example.tddapp.R
import com.example.tddapp.domain.entity.PlaylistCategory
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class PlaylistCategoryImageMapperTest(
    private val category: PlaylistCategory,
    private val expectedDrawable: Int
) {
    private lateinit var mapper: PlaylistCategoryImageMapper
    @Before
    fun setup() {
        mapper = PlaylistCategoryImageMapper()
    }

    @Test
    fun `category maps to correct drawable`() {
        val drawable = mapper.map(category)
        assertEquals(expectedDrawable, drawable)
    }

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{0} maps to {1}")
        fun data(): Collection<Array<Any>> {
            return listOf(
                arrayOf(PlaylistCategory.ROCK, R.drawable.ic_rock),
                arrayOf(PlaylistCategory.POP, R.drawable.ic_playlist),
                arrayOf(PlaylistCategory.JAZZ, R.drawable.ic_playlist),
                arrayOf(PlaylistCategory.ELECTRO, R.drawable.ic_playlist),
                arrayOf(PlaylistCategory.HOUSE, R.drawable.ic_playlist),
                arrayOf(PlaylistCategory.MIXED, R.drawable.ic_playlist),
            )
        }
    }
}