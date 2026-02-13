package com.lifesidequest.di

import com.lifesidequest.data.repository.AchievementRepositoryImpl
import com.lifesidequest.data.repository.CharacterRepositoryImpl
import com.lifesidequest.data.repository.QuestRepositoryImpl
import com.lifesidequest.data.repository.SettingsRepositoryImpl
import com.lifesidequest.domain.repository.AchievementRepository
import com.lifesidequest.domain.repository.CharacterRepository
import com.lifesidequest.domain.repository.QuestRepository
import com.lifesidequest.domain.repository.SettingsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindQuestRepository(impl: QuestRepositoryImpl): QuestRepository

    @Binds
    @Singleton
    abstract fun bindCharacterRepository(impl: CharacterRepositoryImpl): CharacterRepository

    @Binds
    @Singleton
    abstract fun bindAchievementRepository(impl: AchievementRepositoryImpl): AchievementRepository

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(impl: SettingsRepositoryImpl): SettingsRepository
}

