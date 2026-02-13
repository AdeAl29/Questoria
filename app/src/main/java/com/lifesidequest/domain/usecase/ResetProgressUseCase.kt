package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.repository.AchievementRepository
import com.lifesidequest.domain.repository.CharacterRepository
import com.lifesidequest.domain.repository.QuestRepository
import com.lifesidequest.domain.repository.SettingsRepository
import javax.inject.Inject

class ResetProgressUseCase @Inject constructor(
    private val questRepository: QuestRepository,
    private val characterRepository: CharacterRepository,
    private val achievementRepository: AchievementRepository,
    private val settingsRepository: SettingsRepository,
    private val initializeGameDataUseCase: InitializeGameDataUseCase,
) {
    suspend operator fun invoke() {
        val username = settingsRepository.getUsername()
        questRepository.resetQuests()
        achievementRepository.resetAchievements()
        characterRepository.resetCharacter(name = username, avatar = "??")
        settingsRepository.resetProgressSettings()
        initializeGameDataUseCase()
    }
}

