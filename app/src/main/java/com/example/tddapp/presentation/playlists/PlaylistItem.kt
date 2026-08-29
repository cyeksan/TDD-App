package com.example.tddapp.presentation.playlists

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.SemanticsPropertyKey
import androidx.compose.ui.semantics.SemanticsPropertyReceiver
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.tddapp.domain.entity.Playlist
import com.example.tddapp.presentation.mapper.PlaylistCategoryImageMapper

val PlaylistIconResKey = SemanticsPropertyKey<Int>("PlaylistIconRes")
var SemanticsPropertyReceiver.playlistIconRes by PlaylistIconResKey

val PlaylistItemKey = SemanticsPropertyKey<Boolean>("PlaylistItem")
var SemanticsPropertyReceiver.playlistItem by PlaylistItemKey

@Composable
fun PlaylistItem(
    modifier: Modifier,
    playlist: Playlist,
    mapper: PlaylistCategoryImageMapper,
) {
    Row(
        modifier = modifier
            .testTag("playlist_item_${playlist.id}")
            .semantics {
                playlistItem = true
            }
            .padding(vertical = 8.dp),
    ) {
        Image(
            painter = painterResource(id = mapper.map(playlist.category)),
            contentDescription = "${playlist.name} icon",
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .size(48.dp)
                .semantics {
                    playlistIconRes = mapper.map(playlist.category)
                },
        )
        Column {
            Text(playlist.name)
            Text(playlist.category.displayName)
        }
    }
}
