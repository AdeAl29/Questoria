package com.lifesidequest.core.util

import kotlin.math.max

object XpUtils {
    fun progress(currentXp: Int, requiredXp: Int): Float {
        return if (requiredXp <= 0) 0f else (max(currentXp, 0).toFloat() / requiredXp.toFloat()).coerceIn(0f, 1f)
    }
}

