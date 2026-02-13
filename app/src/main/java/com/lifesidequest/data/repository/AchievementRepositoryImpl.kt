package com.lifesidequest.data.repository

import com.lifesidequest.data.local.AchievementDao
import com.lifesidequest.data.model.toDomain
import com.lifesidequest.data.model.toEntity
import com.lifesidequest.domain.model.Achievement
import com.lifesidequest.domain.repository.AchievementRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AchievementRepositoryImpl @Inject constructor(
    private val achievementDao: AchievementDao,
) : AchievementRepository {

    override fun observeAchievements(): Flow<List<Achievement>> {
        return achievementDao.observeAchievements().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun getAchievements(): List<Achievement> {
        return achievementDao.getAchievements().map { it.toDomain() }
    }

    override suspend fun upsertAchievement(achievement: Achievement) {
        achievementDao.upsertAchievement(achievement.toEntity())
    }

    override suspend fun unlockByTitle(title: String) {
        achievementDao.unlockByTitle(title)
    }

    override suspend fun resetAchievements() {
        achievementDao.deleteAll()
    }
}

