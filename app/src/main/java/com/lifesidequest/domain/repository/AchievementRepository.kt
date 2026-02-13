package com.lifesidequest.domain.repository

import com.lifesidequest.domain.model.Achievement
import kotlinx.coroutines.flow.Flow

interface AchievementRepository {
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun getAchievements(): List<Achievement>
    suspend fun upsertAchievement(achievement: Achievement)
    suspend fun unlockByTitle(title: String)
    suspend fun resetAchievements()
}

