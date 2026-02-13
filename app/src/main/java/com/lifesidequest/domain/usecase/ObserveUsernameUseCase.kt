package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveUsernameUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository,
) {
    operator fun invoke(): Flow<String> = settingsRepository.observeUsername()
}

