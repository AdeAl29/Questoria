package com.lifesidequest.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDao {
    @Query("SELECT * FROM character WHERE id = 1 LIMIT 1")
    fun observeCharacter(): Flow<CharacterEntity?>

    @Query("SELECT * FROM character WHERE id = 1 LIMIT 1")
    suspend fun getCharacter(): CharacterEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCharacter(character: CharacterEntity)

    @Query("DELETE FROM character")
    suspend fun deleteAll()
}

