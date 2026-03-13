package com.example.h11k

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent


class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action == Intent.ACTION_BOOT_COMPLETED) {
            if (isReminderEnabled(context)) {
                scheduleDailyReminder(context)
            }
        }
    }

    private fun isReminderEnabled(context: Context): Boolean {
        return ReminderManager.isReminderEnabled(context)
    }

    private fun scheduleDailyReminder(context: Context) {
        ReminderManager.scheduleDailyReminder(context)
    }
}