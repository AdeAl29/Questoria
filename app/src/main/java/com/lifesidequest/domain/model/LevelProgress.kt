package com.lifesidequest.domain.model

data class LevelProgress(
    val level: Int,
    val currentXp: Int,
    val xpForNextLevel: Int,
    val levelUps: Int,
)

