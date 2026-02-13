package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.model.Quest
import com.lifesidequest.domain.repository.QuestRepository
import javax.inject.Inject

class UpdateQuestUseCase @Inject constructor(
    private val questRepository: QuestRepository,
    private val calculateXpUseCase: CalculateXpUseCase,
) {
    suspend operator fun invoke(quest: Quest) {
        questRepository.updateQuest(
            quest.copy(xpReward = calculateXpUseCase(quest.difficulty))
        )
    }
}

