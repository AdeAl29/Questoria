package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.model.Quest
import com.lifesidequest.domain.repository.QuestRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveAllQuestsUseCase @Inject constructor(
    private val questRepository: QuestRepository,
) {
    operator fun invoke(): Flow<List<Quest>> = questRepository.observeAllQuests()
}

