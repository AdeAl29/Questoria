package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.model.Achievement
import com.lifesidequest.domain.model.Character
import com.lifesidequest.domain.repository.AchievementRepository
import com.lifesidequest.domain.repository.CharacterRepository
import com.lifesidequest.domain.repository.QuestRepository
import com.lifesidequest.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class InitializeGameDataUseCase @Inject constructor(
    private val questRepository: QuestRepository,
    private val characterRepository: CharacterRepository,
    private val achievementRepository: AchievementRepository,
    private val settingsRepository: SettingsRepository,
    private val calculateXpUseCase: CalculateXpUseCase,
) {
    suspend operator fun invoke() {
        if (characterRepository.getCharacter() == null) {
            val username = settingsRepository.getUsername()
            characterRepository.upsertCharacter(
                Character(
                    id = 1,
                    name = username,
                    level = 1,
                    currentXp = 0,
                    avatar = "??",
                )
            )
        }

        if (achievementRepository.getAchievements().isEmpty()) {
            starterAchievements.forEach { achievementRepository.upsertAchievement(it) }
        }

        if (questRepository.observeAllQuests().first().isEmpty()) {
            starterQuests.forEach { starter ->
                questRepository.addQuest(
                    com.lifesidequest.domain.model.Quest(
                        title = starter.title,
                        description = starter.description,
                        difficulty = starter.difficulty,
                        xpReward = calculateXpUseCase(starter.difficulty),
                        isCompleted = false,
                        createdDate = System.currentTimeMillis(),
                    )
                )
            }
        }
    }

    private data class StarterQuest(val title: String, val description: String, val difficulty: Int)

    private val starterQuests = listOf(
        StarterQuest("Morning Stretch", "Do a 10 minute mobility routine", 1),
        StarterQuest("Deep Work Sprint", "Focus for 45 minutes on your top priority", 2),
        StarterQuest("Workout Session", "Complete a full training session", 3),
    )

    private val starterAchievements = listOf(
        Achievement(
            title = "First Quest Complete",
            description = "Finish your first real-life quest",
            isUnlocked = false,
            requiredLevel = 1,
        ),
        Achievement(
            title = "Reach Level 5",
            description = "Become a rising hero at level 5",
            isUnlocked = false,
            requiredLevel = 5,
        ),
        Achievement(
            title = "Reach Level 10",
            description = "Achieve veteran status at level 10",
            isUnlocked = false,
            requiredLevel = 10,
        ),
        Achievement(
            title = "3 Day Streak",
            description = "Complete quests for three days in a row",
            isUnlocked = false,
            requiredLevel = 1,
        ),
        Achievement(
            title = "7 Day Streak",
            description = "Complete quests for seven days in a row",
            isUnlocked = false,
            requiredLevel = 1,
        ),
    )
}

