package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.repository.CharacterRepository
import com.lifesidequest.domain.repository.QuestRepository
import com.lifesidequest.domain.repository.SettingsRepository
import javax.inject.Inject

data class CompleteQuestResult(
    val leveledUp: Boolean,
    val levelUps: Int,
    val newLevel: Int,
    val streak: Int,
    val unlockedAchievements: List<String>,
)

class CompleteQuestUseCase @Inject constructor(
    private val questRepository: QuestRepository,
    private val characterRepository: CharacterRepository,
    private val settingsRepository: SettingsRepository,
    private val levelUpUseCase: LevelUpUseCase,
    private val unlockAchievementUseCase: UnlockAchievementUseCase,
) {
    suspend operator fun invoke(questId: Long): CompleteQuestResult {
        val quest = questRepository.getQuestById(questId)
            ?: return CompleteQuestResult(false, 0, 1, 0, emptyList())

        if (quest.isCompleted) {
            val character = characterRepository.getCharacter()
            val streak = settingsRepository.getDailyStreak()
            return CompleteQuestResult(
                leveledUp = false,
                levelUps = 0,
                newLevel = character?.level ?: 1,
                streak = streak,
                unlockedAchievements = emptyList(),
            )
        }

        questRepository.markQuestCompleted(questId, true)
        val character = characterRepository.getCharacter()
            ?: return CompleteQuestResult(false, 0, 1, 0, emptyList())

        val levelProgress = levelUpUseCase(
            currentLevel = character.level,
            currentXp = character.currentXp,
            gainedXp = quest.xpReward,
        )

        characterRepository.updateCharacter(
            character.copy(
                level = levelProgress.level,
                currentXp = levelProgress.currentXp,
            )
        )

        val streak = settingsRepository.recordQuestCompletion(System.currentTimeMillis())
        val totalCompleted = questRepository.getCompletedQuestCount()
        val unlocked = unlockAchievementUseCase(
            level = levelProgress.level,
            totalCompleted = totalCompleted,
            streak = streak,
        )

        return CompleteQuestResult(
            leveledUp = levelProgress.levelUps > 0,
            levelUps = levelProgress.levelUps,
            newLevel = levelProgress.level,
            streak = streak,
            unlockedAchievements = unlocked,
        )
    }
}

