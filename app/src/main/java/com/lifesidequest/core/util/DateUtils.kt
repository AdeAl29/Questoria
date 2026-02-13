package com.lifesidequest.core.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

object DateUtils {
    private const val DAY_MILLIS = 24 * 60 * 60 * 1000L

    fun startOfDay(timestampMillis: Long): Long {
        val zoneOffset = TimeZone.getDefault().getOffset(timestampMillis)
        val localMillis = timestampMillis + zoneOffset
        val startLocal = localMillis - (localMillis % DAY_MILLIS)
        return startLocal - zoneOffset
    }

    fun endOfDay(timestampMillis: Long): Long = startOfDay(timestampMillis) + DAY_MILLIS - 1

    fun formatShortDate(timestampMillis: Long): String {
        return SimpleDateFormat("dd MMM", Locale.getDefault()).format(Date(timestampMillis))
    }
}

