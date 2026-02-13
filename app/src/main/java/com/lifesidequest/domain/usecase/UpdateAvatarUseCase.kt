package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.repository.CharacterRepository
import javax.inject.Inject

class UpdateAvatarUseCase @Inject constructor(
    private val characterRepository: CharacterRepository,
) {
    suspend operator fun invoke(avatar: String) {
        val character = characterRepository.getCharacter() ?: return
        characterRepository.updateCharacter(character.copy(avatar = avatar))
    }
}

