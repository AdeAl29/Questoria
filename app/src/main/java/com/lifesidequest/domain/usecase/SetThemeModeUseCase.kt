package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.repository.SettingsRepository
import javax.inject.Inject

class SetThemeModeUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository,
) {
    suspend operator fun invoke(themeMode: com.lifesidequest.domain.model.ThemeMode) {
        settingsRepository.setThemeMode(themeMode)
    }
}

