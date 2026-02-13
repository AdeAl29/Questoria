package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.repository.AchievementRepository
import javax.inject.Inject

class UnlockAchievementUseCase @Inject constructor(
    private val achievementRepository: AchievementRepository,
) {
    suspend operator fun invoke(level: Int, totalCompleted: Int, streak: Int): List<String> {
        val unlocked = mutableListOf<String>()

        if (totalCompleted >= 1) {
            unlocked += unlock("First Quest Complete")
        }
        if (level >= 5) {
            unlocked += unlock("Reach Level 5")
        }
        if (level >= 10) {
            unlocked += unlock("Reach Level 10")
        }
        if (streak >= 3) {
            unlocked += unlock("3 Day Streak")
        }
        if (streak >= 7) {
            unlocked += unlock("7 Day Streak")
        }

        return unlocked
    }

    private suspend fun unlock(title: String): List<String> {
        val current = achievementRepository.getAchievements().firstOrNull { it.title == title } ?: return emptyList()
        if (current.isUnlocked) return emptyList()
        achievementRepository.unlockByTitle(title)
        return listOf(title)
    }
}

