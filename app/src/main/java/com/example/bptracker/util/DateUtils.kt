package com.example.bptracker.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateUtils {
    // Built fresh each call so an in-app language switch is reflected
    // immediately, without needing to restart the app.
    fun formatDate(millis: Long): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date(millis))

    fun formatTime(millis: Long): String =
        SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(millis))

    fun formatDisplay(millis: Long): String =
        SimpleDateFormat("EEE, MMM d yyyy 'at' HH:mm", Locale.getDefault()).format(Date(millis))
}
