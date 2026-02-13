package com.lifesidequest.data.model

import com.lifesidequest.data.local.AchievementEntity
import com.lifesidequest.data.local.CharacterEntity
import com.lifesidequest.data.local.QuestEntity
import com.lifesidequest.domain.model.Achievement
import com.lifesidequest.domain.model.Character
import com.lifesidequest.domain.model.Quest

fun QuestEntity.toDomain(): Quest = Quest(
    id = id,
    title = title,
    description = description,
    xpReward = xpReward,
    difficulty = difficulty,
    isCompleted = isCompleted,
    createdDate = createdDate,
)

fun Quest.toEntity(): QuestEntity = QuestEntity(
    id = id,
    title = title,
    description = description,
    xpReward = xpReward,
    difficulty = difficulty,
    isCompleted = isCompleted,
    createdDate = createdDate,
)

fun CharacterEntity.toDomain(): Character = Character(
    id = id,
    name = name,
    level = level,
    currentXp = currentXp,
    avatar = avatar,
)

fun Character.toEntity(): CharacterEntity = CharacterEntity(
    id = id,
    name = name,
    level = level,
    currentXp = currentXp,
    avatar = avatar,
)

fun AchievementEntity.toDomain(): Achievement = Achievement(
    id = id,
    title = title,
    description = description,
    isUnlocked = isUnlocked,
    requiredLevel = requiredLevel,
)

fun Achievement.toEntity(): AchievementEntity = AchievementEntity(
    id = id,
    title = title,
    description = description,
    isUnlocked = isUnlocked,
    requiredLevel = requiredLevel,
)

