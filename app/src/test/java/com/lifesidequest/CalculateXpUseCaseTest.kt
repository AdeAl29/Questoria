package com.lifesidequest

import com.lifesidequest.domain.usecase.CalculateXpUseCase
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculateXpUseCaseTest {

    private val useCase = CalculateXpUseCase()

    @Test
    fun `difficulty one returns 10 xp`() {
        assertEquals(10, useCase(1))
    }

    @Test
    fun `difficulty two returns 25 xp`() {
        assertEquals(25, useCase(2))
    }

    @Test
    fun `difficulty three returns 50 xp`() {
        assertEquals(50, useCase(3))
    }

    @Test
    fun `unknown difficulty falls back to easy xp`() {
        assertEquals(10, useCase(99))
    }
}
