package com.lifesidequest.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [QuestEntity::class, CharacterEntity::class, AchievementEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class LifeSideQuestDatabase : RoomDatabase() {
    abstract fun questDao(): QuestDao
    abstract fun characterDao(): CharacterDao
    abstract fun achievementDao(): AchievementDao
}

