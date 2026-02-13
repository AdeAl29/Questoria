package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.repository.CharacterRepository
import com.lifesidequest.domain.repository.SettingsRepository
import javax.inject.Inject

class UpdateUsernameUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository,
    private val characterRepository: CharacterRepository,
) {
    suspend operator fun invoke(name: String) {
        val updatedName = name.ifBlank { "Adventurer" }
        settingsRepository.setUsername(updatedName)
        val character = characterRepository.getCharacter() ?: return
        characterRepository.updateCharacter(character.copy(name = updatedName))
    }
}

