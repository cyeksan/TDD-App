package com.example.tddapp.presentation.mapper

import com.example.tddapp.R
import com.example.tddapp.domain.entity.PlaylistCategory

class PlaylistCategoryImageMapper {
    fun map(category: PlaylistCategory): Int {
        return when(category) {
            PlaylistCategory.ROCK -> R.drawable.ic_rock
            else -> R.drawable.ic_playlist
        }
    }
}