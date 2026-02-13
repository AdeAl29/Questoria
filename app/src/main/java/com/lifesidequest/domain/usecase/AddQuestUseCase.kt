package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.model.Quest
import com.lifesidequest.domain.repository.QuestRepository
import javax.inject.Inject

class AddQuestUseCase @Inject constructor(
    private val questRepository: QuestRepository,
    private val calculateXpUseCase: CalculateXpUseCase,
) {
    suspend operator fun invoke(
        title: String,
        description: String,
        difficulty: Int,
    ): Long {
        val xp = calculateXpUseCase(difficulty)
        return questRepository.addQuest(
            Quest(
                title = title,
                description = description,
                xpReward = xp,
                difficulty = difficulty,
                isCompleted = false,
                createdDate = System.currentTimeMillis(),
            )
        )
    }
}

