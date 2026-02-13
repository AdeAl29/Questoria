package com.lifesidequest.domain.repository

interface ReminderScheduler {
    fun scheduleDailyReminder()
    fun cancelDailyReminder()
}

