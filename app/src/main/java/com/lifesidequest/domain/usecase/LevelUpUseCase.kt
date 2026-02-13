package com.lifesidequest.domain.usecase

import com.lifesidequest.domain.model.LevelProgress
import javax.inject.Inject

class LevelUpUseCase @Inject constructor() {
    operator fun invoke(currentLevel: Int, currentXp: Int, gainedXp: Int): LevelProgress {
        var level = currentLevel
        var xp = currentXp + gainedXp
        var levelUps = 0
        var required = xpRequiredForNextLevel(level)

        while (xp >= required) {
            xp -= required
            level += 1
            levelUps += 1
            required = xpRequiredForNextLevel(level)
        }

        return LevelProgress(
            level = level,
            currentXp = xp,
            xpForNextLevel = required,
            levelUps = levelUps,
        )
    }

    fun xpRequiredForNextLevel(level: Int): Int {
        return 100 + ((level - 1).coerceAtLeast(0) * 50)
    }
}

