package com.example.tddapp.data.mapper

import com.example.tddapp.data.dto.PlaylistDto
import com.example.tddapp.domain.entity.Playlist
import com.example.tddapp.domain.entity.PlaylistCategory

class PlaylistMapper {
    fun map(playlists: List<PlaylistDto>): List<Playlist> {
        return playlists.map { playlist ->
            Playlist(
                id = playlist.id,
                name = playlist.name,
                category = mapCategory(playlist.category),
            )
        }
    }

    private fun mapCategory(category: String): PlaylistCategory {
        return PlaylistCategory.entries.firstOrNull {
            it.displayName.equals(category, ignoreCase = true)
        } ?: PlaylistCategory.MIXED
    }
}
