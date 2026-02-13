package com.lifesidequest.di

import android.content.Context
import androidx.room.Room
import com.lifesidequest.data.local.AchievementDao
import com.lifesidequest.data.local.CharacterDao
import com.lifesidequest.data.local.LifeSideQuestDatabase
import com.lifesidequest.data.local.QuestDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): LifeSideQuestDatabase {
        return Room.databaseBuilder(
            context,
            LifeSideQuestDatabase::class.java,
            "life_side_quest.db",
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    fun provideQuestDao(database: LifeSideQuestDatabase): QuestDao = database.questDao()

    @Provides
    fun provideCharacterDao(database: LifeSideQuestDatabase): CharacterDao = database.characterDao()

    @Provides
    fun provideAchievementDao(database: LifeSideQuestDatabase): AchievementDao = database.achievementDao()
}

