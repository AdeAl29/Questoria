package com.lifesidequest.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "character")
data class CharacterEntity(
    @PrimaryKey
    val id: Long = 1,
    val name: String,
    val level: Int,
    val currentXp: Int,
    val avatar: String,
)

