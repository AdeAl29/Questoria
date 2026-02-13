package com.lifesidequest.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lifesidequest.domain.model.ThemeMode
import com.lifesidequest.domain.usecase.InitializeGameDataUseCase
import com.lifesidequest.domain.usecase.ObserveOnboardingUseCase
import com.lifesidequest.domain.usecase.ObserveThemeModeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AppUiState(
    val isReady: Boolean = false,
    val onboardingCompleted: Boolean = false,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
)

@HiltViewModel
class AppStateViewModel @Inject constructor(
    observeThemeModeUseCase: ObserveThemeModeUseCase,
    observeOnboardingUseCase: ObserveOnboardingUseCase,
    private val initializeGameDataUseCase: InitializeGameDataUseCase,
) : ViewModel() {

    private val readyState = MutableStateFlow(false)

    val uiState: StateFlow<AppUiState> = combine(
        readyState,
        observeOnboardingUseCase(),
        observeThemeModeUseCase(),
    ) { isReady, onboardingCompleted, themeMode ->
        AppUiState(
            isReady = isReady,
            onboardingCompleted = onboardingCompleted,
            themeMode = themeMode,
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        AppUiState(),
    )

    init {
        viewModelScope.launch {
            initializeGameDataUseCase()
            readyState.value = true
        }
    }
}
