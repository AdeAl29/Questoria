package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.repository.QuestRepository
import javax.inject.Inject

class DeleteQuestUseCase @Inject constructor(
    private val questRepository: QuestRepository,
) {
    suspend operator fun invoke(id: Long) {
        questRepository.deleteQuest(id)
    }
}

