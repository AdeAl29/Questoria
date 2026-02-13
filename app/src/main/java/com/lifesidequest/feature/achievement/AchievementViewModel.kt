package com.lifesidequest.feature.achievement

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lifesidequest.domain.model.Achievement
import com.lifesidequest.domain.usecase.ObserveAchievementsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class AchievementViewModel @Inject constructor(
    observeAchievementsUseCase: ObserveAchievementsUseCase,
) : ViewModel() {

    val achievements: StateFlow<List<Achievement>> = observeAchievementsUseCase()
        .map { it.sortedBy { achievement -> achievement.requiredLevel } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}
