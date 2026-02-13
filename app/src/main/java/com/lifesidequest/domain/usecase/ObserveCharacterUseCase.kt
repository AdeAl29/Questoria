package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.model.Character
import com.lifesidequest.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveCharacterUseCase @Inject constructor(
    private val characterRepository: CharacterRepository,
) {
    operator fun invoke(): Flow<Character> = characterRepository.observeCharacter()
}

