package com.lifesidequest.data.repository

import com.lifesidequest.data.local.QuestDao
import com.lifesidequest.data.model.toDomain
import com.lifesidequest.data.model.toEntity
import com.lifesidequest.domain.model.Quest
import com.lifesidequest.domain.repository.QuestRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class QuestRepositoryImpl @Inject constructor(
    private val questDao: QuestDao,
) : QuestRepository {
    override fun observeAllQuests(): Flow<List<Quest>> {
        return questDao.observeAllQuests().map { list -> list.map { it.toDomain() } }
    }

    override fun observeDailyQuests(dayStartMillis: Long, dayEndMillis: Long): Flow<List<Quest>> {
        return questDao.observeDailyQuests(dayStartMillis, dayEndMillis)
            .map { list -> list.map { it.toDomain() } }
    }

    override fun observeCompletedQuestCount(): Flow<Int> = questDao.observeCompletedQuestCount()

    override suspend fun getCompletedQuestCount(): Int = questDao.getCompletedQuestCount()

    override suspend fun getQuestById(id: Long): Quest? = questDao.getQuestById(id)?.toDomain()

    override suspend fun addQuest(quest: Quest): Long = questDao.insertQuest(quest.toEntity())

    override suspend fun updateQuest(quest: Quest) {
        questDao.updateQuest(quest.toEntity())
    }

    override suspend fun deleteQuest(id: Long) {
        questDao.deleteQuest(id)
    }

    override suspend fun markQuestCompleted(id: Long, completed: Boolean) {
        questDao.markQuestCompleted(id, completed)
    }

    override suspend fun resetQuests() {
        questDao.deleteAll()
    }
}

