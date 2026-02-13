package com.lifesidequest.domain.repository

import com.lifesidequest.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun observeThemeMode(): Flow<ThemeMode>
    suspend fun setThemeMode(mode: ThemeMode)

    fun observeUsername(): Flow<String>
    suspend fun getUsername(): String
    suspend fun setUsername(name: String)

    fun observeOnboardingCompleted(): Flow<Boolean>
    suspend fun setOnboardingCompleted(completed: Boolean)

    fun observeReminderEnabled(): Flow<Boolean>
    suspend fun setReminderEnabled(enabled: Boolean)

    fun observeDailyStreak(): Flow<Int>
    suspend fun getDailyStreak(): Int
    suspend fun recordQuestCompletion(timestampMillis: Long): Int

    suspend fun resetProgressSettings()
}

