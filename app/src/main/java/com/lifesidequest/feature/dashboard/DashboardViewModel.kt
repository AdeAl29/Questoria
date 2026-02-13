package com.lifesidequest.feature.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lifesidequest.domain.model.Character
import com.lifesidequest.domain.model.Quest
import com.lifesidequest.domain.usecase.CompleteQuestUseCase
import com.lifesidequest.domain.usecase.GetDailyQuestUseCase
import com.lifesidequest.domain.usecase.LevelUpUseCase
import com.lifesidequest.domain.usecase.ObserveAllQuestsUseCase
import com.lifesidequest.domain.usecase.ObserveCharacterUseCase
import com.lifesidequest.domain.usecase.ObserveStreakUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DashboardUiState(
    val character: Character = Character(
        id = 1,
        name = "Adventurer",
        level = 1,
        currentXp = 0,
        avatar = "??",
    ),
    val dailyQuests: List<Quest> = emptyList(),
    val streak: Int = 0,
    val totalQuests: Int = 0,
    val requiredXp: Int = 100,
    val highlightedQuestId: Long? = null,
    val showLevelUp: Boolean = false,
    val levelUpLevel: Int = 1,
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    observeCharacterUseCase: ObserveCharacterUseCase,
    getDailyQuestUseCase: GetDailyQuestUseCase,
    observeStreakUseCase: ObserveStreakUseCase,
    observeAllQuestsUseCase: ObserveAllQuestsUseCase,
    private val levelUpUseCase: LevelUpUseCase,
    private val completeQuestUseCase: CompleteQuestUseCase,
) : ViewModel() {

    private val highlightedQuestId = MutableStateFlow<Long?>(null)
    private val showLevelUp = MutableStateFlow(false)
    private val levelUpLevel = MutableStateFlow(1)
    private val _events = MutableSharedFlow<String>()
    val events = _events.asSharedFlow()

    val uiState: StateFlow<DashboardUiState> = combine(
        observeCharacterUseCase(),
        getDailyQuestUseCase(),
        observeStreakUseCase(),
        observeAllQuestsUseCase(),
        highlightedQuestId,
        showLevelUp,
        levelUpLevel,
    ) { character, dailyQuests, streak, allQuests, highlighted, showOverlay, overlayLevel ->
        DashboardUiState(
            character = character,
            dailyQuests = dailyQuests,
            streak = streak,
            totalQuests = allQuests.count(),
            requiredXp = levelUpUseCase.xpRequiredForNextLevel(character.level),
            highlightedQuestId = highlighted,
            showLevelUp = showOverlay,
            levelUpLevel = overlayLevel,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DashboardUiState(),
    )

    fun completeQuest(questId: Long) {
        viewModelScope.launch {
            val result = completeQuestUseCase(questId)
            highlightedQuestId.value = questId
            delay(500)
            highlightedQuestId.value = null

            if (result.leveledUp) {
                levelUpLevel.value = result.newLevel
                showLevelUp.value = true
                _events.emit("Level up! You reached level ${result.newLevel}.")
                delay(1500)
                showLevelUp.value = false
            }
            if (result.unlockedAchievements.isNotEmpty()) {
                _events.emit("Achievement unlocked: ${result.unlockedAchievements.joinToString()}")
            }
        }
    }
}

