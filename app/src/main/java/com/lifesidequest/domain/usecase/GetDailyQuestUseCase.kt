package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.model.Quest
import com.lifesidequest.domain.repository.QuestRepository
import kotlinx.coroutines.flow.Flow
import java.util.Calendar
import javax.inject.Inject

class GetDailyQuestUseCase @Inject constructor(
    private val questRepository: QuestRepository,
) {
    operator fun invoke(referenceMillis: Long = System.currentTimeMillis()): Flow<List<Quest>> {
        val calendar = Calendar.getInstance().apply { timeInMillis = referenceMillis }
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        val dayStart = calendar.timeInMillis
        calendar.add(Calendar.DAY_OF_MONTH, 1)
        val dayEnd = calendar.timeInMillis - 1
        return questRepository.observeDailyQuests(dayStart, dayEnd)
    }
}

