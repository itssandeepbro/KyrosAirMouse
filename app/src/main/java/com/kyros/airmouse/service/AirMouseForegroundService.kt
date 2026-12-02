package com.kyros.airmouse.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.kyros.airmouse.overlay.FloatingCursorManager

class AirMouseForegroundService : Service() {

    private lateinit var cursorManager: FloatingCursorManager

    override fun onCreate() {
        super.onCreate()
        cursorManager = FloatingCursorManager(this)
        createNotificationChannel()
        startForeground(NOTIFICATION_ID, buildNotification())
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        runCatching { cursorManager.show() }
        return START_STICKY
    }

    override fun onDestroy() {
        cursorManager.hide()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Kyros AirMouse Active",
                NotificationManager.IMPORTANCE_LOW
            )
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
    }

    private fun buildNotification(): Notification {
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Kyros AirMouse")
            .setContentText("Hand-tracking cursor service is running")
            .setSmallIcon(android.R.drawable.ic_menu_camera)
            .setOngoing(true)
            .build()
    }

    companion object {
        private const val CHANNEL_ID = "kyros_airmouse_channel"
        private const val NOTIFICATION_ID = 1001
    }
}
