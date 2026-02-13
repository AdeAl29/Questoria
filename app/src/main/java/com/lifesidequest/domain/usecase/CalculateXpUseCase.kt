package com.lifesidequest.domain.usecase

import javax.inject.Inject

class CalculateXpUseCase @Inject constructor() {
    operator fun invoke(difficulty: Int): Int {
        return when (difficulty) {
            1 -> 10
            2 -> 25
            3 -> 50
            else -> 10
        }
    }
}

