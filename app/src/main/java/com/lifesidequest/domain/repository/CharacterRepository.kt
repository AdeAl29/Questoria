package com.lifesidequest.domain.repository

import com.lifesidequest.domain.model.Character
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {
    fun observeCharacter(): Flow<Character>
    suspend fun getCharacter(): Character?
    suspend fun upsertCharacter(character: Character)
    suspend fun updateCharacter(character: Character)
    suspend fun resetCharacter(name: String, avatar: String)
}

