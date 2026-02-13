package com.lifesidequest.domain.model

data class Character(
    val id: Long = 1,
    val name: String,
    val level: Int,
    val currentXp: Int,
    val avatar: String,
)

