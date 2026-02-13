package com.lifesidequest.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quests")
data class QuestEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val xpReward: Int,
    val difficulty: Int,
    val isCompleted: Boolean,
    val createdDate: Long,
)

