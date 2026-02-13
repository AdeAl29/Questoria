package com.lifesidequest.feature.character

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lifesidequest.domain.model.Character
import com.lifesidequest.domain.usecase.LevelUpUseCase
import com.lifesidequest.domain.usecase.ObserveCharacterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CharacterUiState(
    val character: Character = Character(
        id = 1,
        name = "Adventurer",
        level = 1,
        currentXp = 0,
        avatar = "🧙",
    ),
    val requiredXp: Int = 100,
    val showLevelUp: Boolean = false,
)

@HiltViewModel
class CharacterViewModel @Inject constructor(
    private val observeCharacterUseCase: ObserveCharacterUseCase,
    private val levelUpUseCase: LevelUpUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(CharacterUiState())
    val uiState: StateFlow<CharacterUiState> = _uiState.asStateFlow()

    private var lastKnownLevel = 1

    init {
        viewModelScope.launch {
            observeCharacterUseCase().collect { character ->
                val levelIncreased = character.level > lastKnownLevel
                lastKnownLevel = character.level

                _uiState.update {
                    it.copy(
                        character = character,
                        requiredXp = levelUpUseCase.xpRequiredForNextLevel(character.level),
                        showLevelUp = levelIncreased,
                    )
                }

                if (levelIncreased) {
                    delay(1800)
                    _uiState.update { current -> current.copy(showLevelUp = false) }
                }
            }
        }
    }
}
