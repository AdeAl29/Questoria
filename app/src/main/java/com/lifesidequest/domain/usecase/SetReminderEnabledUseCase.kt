package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.repository.SettingsRepository
import javax.inject.Inject

class SetReminderEnabledUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository,
) {
    suspend operator fun invoke(enabled: Boolean) {
        settingsRepository.setReminderEnabled(enabled)
    }
}

