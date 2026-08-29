package com.example.tddapp.presentation.playlists

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.tddapp.domain.entity.Playlist
import com.example.tddapp.presentation.mapper.PlaylistCategoryImageMapper

@Composable
fun Playlists(
    innerPadding: PaddingValues,
    playlists: List<Playlist>,
    onPlaylistClick: (Playlist) -> Unit,
) {
    LazyColumn(
        modifier = Modifier
            .padding(innerPadding)
            .testTag("playlists_list")
    ) {
        items(playlists) {
            PlaylistItem(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onPlaylistClick(it) },
                playlist = it,
                mapper = PlaylistCategoryImageMapper(),
            )

            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}
