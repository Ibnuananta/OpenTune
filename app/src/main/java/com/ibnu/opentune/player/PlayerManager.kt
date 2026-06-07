package com.ibnu.opentune.player

import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import com.ibnu.opentune.data.model.Track

class PlayerManager(context: Context) {
    private val player = ExoPlayer.Builder(context).build()

    fun play(track: Track) {
        val audioUrl = track.audio ?: return
        player.setMediaItem(MediaItem.fromUri(audioUrl))
        player.prepare()
        player.play()
    }

    fun pause() {
        player.pause()
    }

    fun resume() {
        player.play()
    }

    fun release() {
        player.release()
    }
}
