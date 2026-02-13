package com.lifesidequest

import com.lifesidequest.domain.usecase.LevelUpUseCase
import org.junit.Assert.assertEquals
import org.junit.Test

class LevelUpUseCaseTest {

    private val useCase = LevelUpUseCase()

    @Test
    fun `level one to two requires 100 xp`() {
        assertEquals(100, useCase.xpRequiredForNextLevel(1))
    }

    @Test
    fun `level two to three requires 150 xp`() {
        assertEquals(150, useCase.xpRequiredForNextLevel(2))
    }

    @Test
    fun `gained xp can trigger single level up with carry over`() {
        val result = useCase(currentLevel = 1, currentXp = 90, gainedXp = 25)

        assertEquals(2, result.level)
        assertEquals(15, result.currentXp)
        assertEquals(150, result.xpForNextLevel)
        assertEquals(1, result.levelUps)
    }

    @Test
    fun `gained xp can trigger multiple level ups`() {
        val result = useCase(currentLevel = 1, currentXp = 0, gainedXp = 280)

        assertEquals(3, result.level)
        assertEquals(30, result.currentXp)
        assertEquals(200, result.xpForNextLevel)
        assertEquals(2, result.levelUps)
    }
}
