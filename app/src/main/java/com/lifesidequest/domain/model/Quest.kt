package com.lifesidequest.domain.model

data class Quest(
    val id: Long = 0,
    val title: String,
    val description: String,
    val xpReward: Int,
    val difficulty: Int,
    val isCompleted: Boolean,
    val createdDate: Long,
)

