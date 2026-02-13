package com.lifesidequest.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.lifesidequest.domain.model.ThemeMode
import com.lifesidequest.domain.repository.SettingsRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.time.Instant
import java.time.ZoneId
import javax.inject.Inject
import javax.inject.Singleton

private val Context.lifeSideQuestDataStore: DataStore<Preferences> by preferencesDataStore(name = "life_side_quest_settings")

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
) : SettingsRepository {

    private val dataStore: DataStore<Preferences> = context.lifeSideQuestDataStore

    override fun observeThemeMode(): Flow<ThemeMode> {
        return dataStore.data.map { prefs ->
            when (prefs[PreferencesKeys.THEME_MODE] ?: ThemeMode.SYSTEM.name) {
                ThemeMode.DARK.name -> ThemeMode.DARK
                ThemeMode.LIGHT.name -> ThemeMode.LIGHT
                else -> ThemeMode.SYSTEM
            }
        }
    }

    override suspend fun setThemeMode(mode: ThemeMode) {
        dataStore.edit { prefs ->
            prefs[PreferencesKeys.THEME_MODE] = mode.name
        }
    }

    override fun observeUsername(): Flow<String> {
        return dataStore.data.map { prefs -> prefs[PreferencesKeys.USERNAME] ?: "Adventurer" }
    }

    override suspend fun getUsername(): String {
        return dataStore.data.first()[PreferencesKeys.USERNAME] ?: "Adventurer"
    }

    override suspend fun setUsername(name: String) {
        dataStore.edit { prefs ->
            prefs[PreferencesKeys.USERNAME] = name.ifBlank { "Adventurer" }
        }
    }

    override fun observeOnboardingCompleted(): Flow<Boolean> {
        return dataStore.data.map { prefs -> prefs[PreferencesKeys.ONBOARDING_COMPLETED] ?: false }
    }

    override suspend fun setOnboardingCompleted(completed: Boolean) {
        dataStore.edit { prefs ->
            prefs[PreferencesKeys.ONBOARDING_COMPLETED] = completed
        }
    }

    override fun observeReminderEnabled(): Flow<Boolean> {
        return dataStore.data.map { prefs -> prefs[PreferencesKeys.REMINDER_ENABLED] ?: false }
    }

    override suspend fun setReminderEnabled(enabled: Boolean) {
        dataStore.edit { prefs ->
            prefs[PreferencesKeys.REMINDER_ENABLED] = enabled
        }
    }

    override fun observeDailyStreak(): Flow<Int> {
        return dataStore.data.map { prefs -> prefs[PreferencesKeys.DAILY_STREAK] ?: 0 }
    }

    override suspend fun getDailyStreak(): Int {
        return dataStore.data.first()[PreferencesKeys.DAILY_STREAK] ?: 0
    }

    override suspend fun recordQuestCompletion(timestampMillis: Long): Int {
        val currentDay = dayToken(timestampMillis)
        val prefs = dataStore.data.first()
        val lastCompletedDay = prefs[PreferencesKeys.LAST_COMPLETED_DAY] ?: -1
        val currentStreak = prefs[PreferencesKeys.DAILY_STREAK] ?: 0

        val newStreak = when {
            lastCompletedDay == currentDay -> currentStreak
            lastCompletedDay == currentDay - 1 -> currentStreak + 1
            else -> 1
        }

        dataStore.edit { mutablePrefs ->
            mutablePrefs[PreferencesKeys.LAST_COMPLETED_DAY] = currentDay
            mutablePrefs[PreferencesKeys.DAILY_STREAK] = newStreak
        }

        return newStreak
    }

    override suspend fun resetProgressSettings() {
        dataStore.edit { prefs ->
            prefs[PreferencesKeys.DAILY_STREAK] = 0
            prefs[PreferencesKeys.LAST_COMPLETED_DAY] = -1
        }
    }

    private object PreferencesKeys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val USERNAME = stringPreferencesKey("username")
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val DAILY_STREAK = intPreferencesKey("daily_streak")
        val LAST_COMPLETED_DAY = intPreferencesKey("last_completed_day")
    }

    private fun dayToken(timestampMillis: Long): Int {
        return Instant.ofEpochMilli(timestampMillis)
            .atZone(ZoneId.systemDefault())
            .toLocalDate()
            .toEpochDay()
            .toInt()
    }
}

