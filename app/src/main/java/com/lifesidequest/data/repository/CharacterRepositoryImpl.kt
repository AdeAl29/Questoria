package com.lifesidequest.data.repository

import com.lifesidequest.data.local.CharacterDao
import com.lifesidequest.data.model.toDomain
import com.lifesidequest.data.model.toEntity
import com.lifesidequest.domain.model.Character
import com.lifesidequest.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val characterDao: CharacterDao,
) : CharacterRepository {

    override fun observeCharacter(): Flow<Character> {
        return characterDao.observeCharacter().map { entity ->
            entity?.toDomain() ?: Character(
                id = 1,
                name = "Adventurer",
                level = 1,
                currentXp = 0,
                avatar = "???",
            )
        }
    }

    override suspend fun getCharacter(): Character? = characterDao.getCharacter()?.toDomain()

    override suspend fun upsertCharacter(character: Character) {
        characterDao.upsertCharacter(character.toEntity())
    }

    override suspend fun updateCharacter(character: Character) {
        characterDao.upsertCharacter(character.toEntity())
    }

    override suspend fun resetCharacter(name: String, avatar: String) {
        characterDao.deleteAll()
        characterDao.upsertCharacter(
            com.lifesidequest.data.local.CharacterEntity(
                id = 1,
                name = name,
                level = 1,
                currentXp = 0,
                avatar = avatar,
            )
        )
    }
}

