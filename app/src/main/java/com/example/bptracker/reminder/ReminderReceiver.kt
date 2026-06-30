package com.example.bptracker.reminder

import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.bptracker.BPTrackerApp
import com.example.bptracker.MainActivity
import com.example.bptracker.R
import com.example.bptracker.util.LocaleHelper

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        // Wrap so the notification text respects the user's chosen app
        // language even if it differs from the phone's system language.
        val localizedContext = LocaleHelper.wrap(context)
        showNotification(localizedContext)
        ReminderScheduler.rescheduleNextDay(context)
    }

    private fun showNotification(context: Context) {
        val openAppIntent = Intent(context, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            context, 0, openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, BPTrackerApp.REMINDER_CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(context.getString(R.string.notif_title))
            .setContentText(context.getString(R.string.notif_text))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(context).apply {
            try {
                notify(1, notification)
            } catch (_: SecurityException) {
                // Permission not granted; silently skip.
            }
        }
    }
}
