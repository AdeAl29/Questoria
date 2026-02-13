package com.lifesidequest.domain.repository

import com.lifesidequest.domain.model.Quest
import kotlinx.coroutines.flow.Flow

interface QuestRepository {
    fun observeAllQuests(): Flow<List<Quest>>
    fun observeDailyQuests(dayStartMillis: Long, dayEndMillis: Long): Flow<List<Quest>>
    fun observeCompletedQuestCount(): Flow<Int>
    suspend fun getCompletedQuestCount(): Int
    suspend fun getQuestById(id: Long): Quest?
    suspend fun addQuest(quest: Quest): Long
    suspend fun updateQuest(quest: Quest)
    suspend fun deleteQuest(id: Long)
    suspend fun markQuestCompleted(id: Long, completed: Boolean)
    suspend fun resetQuests()
}

