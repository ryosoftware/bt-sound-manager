package com.ryosoftware.bt_sound_manager.core.util

import android.content.Context
import android.text.format.DateFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** Time of day with seconds, following the 12 or 24 hour setting of the device. */
fun formatEventTime(context: Context, utcMillis: Long): String {
    val skeleton = if (DateFormat.is24HourFormat(context)) "Hms" else "hms"
    val pattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), skeleton)
    return SimpleDateFormat(pattern, Locale.getDefault()).format(Date(utcMillis))
}
