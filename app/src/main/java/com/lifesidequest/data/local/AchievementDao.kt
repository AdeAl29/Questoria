package com.lifesidequest.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AchievementDao {
    @Query("SELECT * FROM achievements ORDER BY requiredLevel ASC, id ASC")
    fun observeAchievements(): Flow<List<AchievementEntity>>

    @Query("SELECT * FROM achievements ORDER BY requiredLevel ASC, id ASC")
    suspend fun getAchievements(): List<AchievementEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAchievement(achievement: AchievementEntity)

    @Query("UPDATE achievements SET isUnlocked = 1 WHERE title = :title")
    suspend fun unlockByTitle(title: String)

    @Query("DELETE FROM achievements")
    suspend fun deleteAll()
}

