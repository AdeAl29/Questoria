package com.lifesidequest.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface QuestDao {
    @Query("SELECT * FROM quests ORDER BY isCompleted ASC, createdDate DESC")
    fun observeAllQuests(): Flow<List<QuestEntity>>

    @Query(
        "SELECT * FROM quests WHERE (createdDate BETWEEN :dayStartMillis AND :dayEndMillis) OR isCompleted = 0 ORDER BY isCompleted ASC, createdDate DESC"
    )
    fun observeDailyQuests(dayStartMillis: Long, dayEndMillis: Long): Flow<List<QuestEntity>>

    @Query("SELECT COUNT(*) FROM quests WHERE isCompleted = 1")
    fun observeCompletedQuestCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM quests WHERE isCompleted = 1")
    suspend fun getCompletedQuestCount(): Int

    @Query("SELECT * FROM quests WHERE id = :id LIMIT 1")
    suspend fun getQuestById(id: Long): QuestEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuest(quest: QuestEntity): Long

    @Update
    suspend fun updateQuest(quest: QuestEntity)

    @Query("DELETE FROM quests WHERE id = :id")
    suspend fun deleteQuest(id: Long)

    @Query("UPDATE quests SET isCompleted = :completed WHERE id = :id")
    suspend fun markQuestCompleted(id: Long, completed: Boolean)

    @Query("DELETE FROM quests")
    suspend fun deleteAll()
}

