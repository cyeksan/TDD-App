package com.example.tddapp.domain.entity

data class Playlist(
    val id: Int,
    val name: String,
    val category: PlaylistCategory,
)

enum class PlaylistCategory(val displayName: String) {
    ROCK("rock"),
    JAZZ("jazz"),
    MIXED("mixed"),
    ELECTRO("electro"),
    POP("pop"),
    HOUSE("house"),
}
