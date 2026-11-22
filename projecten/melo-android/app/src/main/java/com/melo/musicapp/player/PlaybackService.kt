package com.melo.musicapp.player

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.melo.musicapp.MainActivity
import com.melo.musicapp.R
import com.melo.musicapp.model.SoundTrack

class PlaybackService : Service() {

    companion object {
        const val CHANNEL_ID = "melo_playback_channel"
        const val NOTIFICATION_ID = 1001

        const val ACTION_PLAY = "com.melo.musicapp.ACTION_PLAY"
        const val ACTION_PAUSE = "com.melo.musicapp.ACTION_PAUSE"
        const val ACTION_NEXT = "com.melo.musicapp.ACTION_NEXT"
        const val ACTION_PREV = "com.melo.musicapp.ACTION_PREV"
        const val ACTION_STOP = "com.melo.musicapp.ACTION_STOP"

        var activePlayer: MeloPlayer? = null

        fun startService(context: Context, track: SoundTrack, isPlaying: Boolean) {
            val intent = Intent(context, PlaybackService::class.java).apply {
                putExtra("track_title", track.title)
                putExtra("track_author", track.author)
                putExtra("is_playing", isPlaying)
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }

        fun stopService(context: Context) {
            context.stopService(Intent(context, PlaybackService::class.java))
        }
    }

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_PLAY, ACTION_PAUSE -> activePlayer?.togglePlayPause()
            ACTION_NEXT -> activePlayer?.playNext()
            ACTION_PREV -> activePlayer?.playPrevious()
            ACTION_STOP -> {
                activePlayer?.stop()
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
                return START_NOT_STICKY
            }
        }

        val title = intent?.getStringExtra("track_title") ?: "Melo Sound Loop"
        val author = intent?.getStringExtra("track_author") ?: "@melo.musicapp"
        val isPlaying = intent?.getBooleanExtra("is_playing", true) ?: true

        val notification = buildNotification(title, author, isPlaying)
        startForeground(NOTIFICATION_ID, notification)

        return START_STICKY
    }

    private fun buildNotification(title: String, author: String, isPlaying: Boolean): Notification {
        val openAppIntent = PendingIntent.getActivity(
            this,
            0,
            Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_SINGLE_TOP
            },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val prevIntent = PendingIntent.getService(
            this, 1,
            Intent(this, PlaybackService::class.java).apply { action = ACTION_PREV },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val playPauseIntent = PendingIntent.getService(
            this, 2,
            Intent(this, PlaybackService::class.java).apply {
                action = if (isPlaying) ACTION_PAUSE else ACTION_PLAY
            },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val nextIntent = PendingIntent.getService(
            this, 3,
            Intent(this, PlaybackService::class.java).apply { action = ACTION_NEXT },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_melo_notification)
            .setContentTitle(title)
            .setContentText(author)
            .setContentIntent(openAppIntent)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setOngoing(isPlaying)
            .addAction(android.R.drawable.ic_media_previous, "Prev", prevIntent)
            .addAction(if (isPlaying) android.R.drawable.ic_media_pause else android.R.drawable.ic_media_play, if (isPlaying) "Pause" else "Play", playPauseIntent)
            .addAction(android.R.drawable.ic_media_next, "Next", nextIntent)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Melo Playback",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Background playback and lock screen media controls"
                setShowBadge(false)
            }
            val manager = getSystemService(NotificationManager::class.java)
            manager?.createNotificationChannel(channel)
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        super.onDestroy()
        stopForeground(STOP_FOREGROUND_REMOVE)
    }
}
