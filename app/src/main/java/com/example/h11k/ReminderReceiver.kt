package com.example.h11k

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        showHighPriorityNotification(context, "Время таблетки!")
        scheduleNextReminder(context)
    }

    private fun showHighPriorityNotification(context: Context, text: String) {
        ReminderManager.showNotification(context, text)
    }

    private fun scheduleNextReminder(context: Context) {
        ReminderManager.scheduleDailyReminder(context)
    }
}