package com.example.bptracker.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            if (ReminderScheduler.isEnabled(context)) {
                ReminderScheduler.armAlarm(
                    context,
                    ReminderScheduler.getHour(context),
                    ReminderScheduler.getMinute(context)
                )
            }
        }
    }
}
