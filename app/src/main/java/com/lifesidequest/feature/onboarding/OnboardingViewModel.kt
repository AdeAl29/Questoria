package com.lifesidequest.feature.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lifesidequest.domain.usecase.SetOnboardingCompletedUseCase
import com.lifesidequest.domain.usecase.UpdateAvatarUseCase
import com.lifesidequest.domain.usecase.UpdateUsernameUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class OnboardingUiState(
    val name: String = "",
    val selectedAvatar: String = "??",
    val isSubmitting: Boolean = false,
    val completed: Boolean = false,
)

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val updateUsernameUseCase: UpdateUsernameUseCase,
    private val updateAvatarUseCase: UpdateAvatarUseCase,
    private val setOnboardingCompletedUseCase: SetOnboardingCompletedUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    val avatars = listOf("??", "???", "??", "??", "??", "??")

    fun onNameChanged(value: String) {
        _uiState.update { it.copy(name = value) }
    }

    fun onAvatarSelected(avatar: String) {
        _uiState.update { it.copy(selectedAvatar = avatar) }
    }

    fun completeOnboarding() {
        val snapshot = uiState.value
        viewModelScope.launch {
            _uiState.update { it.copy(isSubmitting = true) }
            updateUsernameUseCase(snapshot.name)
            updateAvatarUseCase(snapshot.selectedAvatar)
            setOnboardingCompletedUseCase(true)
            _uiState.update { it.copy(isSubmitting = false, completed = true) }
        }
    }
}

