package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.model.Achievement
import com.lifesidequest.domain.repository.AchievementRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveAchievementsUseCase @Inject constructor(
    private val achievementRepository: AchievementRepository,
) {
    operator fun invoke(): Flow<List<Achievement>> = achievementRepository.observeAchievements()
}

