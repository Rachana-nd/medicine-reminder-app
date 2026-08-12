package com.example.medreminder

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.RingtoneManager
import android.os.Build
import androidx.core.app.NotificationCompat

class AlarmReceiver : BroadcastReceiver() {

    companion object {

        var ringtone: android.media.Ringtone? = null
    }

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {

        val medicineName =
            intent.getStringExtra("medicineName")
                ?: "Medicine"

        val retryCount =
            intent.getIntExtra("retryCount", 0)

        val channelId = "medicine_channel"

        val notificationManager =
            context.getSystemService(
                Context.NOTIFICATION_SERVICE
            ) as NotificationManager

        val soundUri = when (retryCount) {

            2 -> RingtoneManager.getDefaultUri(
                RingtoneManager.TYPE_ALARM
            )

            else -> RingtoneManager.getDefaultUri(
                RingtoneManager.TYPE_NOTIFICATION
            )
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val importance = when (retryCount) {

                2 -> NotificationManager.IMPORTANCE_HIGH

                else -> NotificationManager.IMPORTANCE_DEFAULT
            }

            val channel = NotificationChannel(
                channelId,
                "Medicine Reminder",
                importance
            )

            channel.enableVibration(true)

            if (retryCount == 2) {

                channel.vibrationPattern = longArrayOf(
                    0,
                    1000,
                    500,
                    1000
                )
            }

            val audioAttributes = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ALARM)
                .build()

            channel.setSound(
                soundUri,
                audioAttributes
            )

            notificationManager.createNotificationChannel(
                channel
            )
        }

        if (retryCount == 2) {

            ringtone = RingtoneManager.getRingtone(
                context,
                soundUri
            )

            ringtone?.play()
        }

        android.os.Handler(
            android.os.Looper.getMainLooper()
        ).postDelayed({

            ringtone?.stop()

            ringtone = null

        }, 8000)

        val title = when (retryCount) {

            0 -> "Medicine Reminder 💊"

            1 -> "Reminder Again ⏰"

            else -> "MISSED MEDICINE ALERT 🚨"
        }

        val message = when (retryCount) {

            0 -> "Time to take $medicineName"

            1 -> "Please take $medicineName now"

            else -> "You may have missed $medicineName"
        }

        val launchIntent = Intent(
            context,
            MainActivity::class.java
        ).apply {

            putExtra(
                "openHome",
                true
            )

            flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            launchIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or
                    PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(
            context,
            channelId
        )
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(message)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setPriority(
                NotificationCompat.PRIORITY_HIGH
            )
            .build()

        notificationManager.notify(
            System.currentTimeMillis().toInt(),
            notification
        )
    }
}