package com.lifesidequest.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lifesidequest.domain.model.ThemeMode
import com.lifesidequest.domain.repository.ReminderScheduler
import com.lifesidequest.domain.usecase.ObserveReminderEnabledUseCase
import com.lifesidequest.domain.usecase.ObserveThemeModeUseCase
import com.lifesidequest.domain.usecase.ObserveUsernameUseCase
import com.lifesidequest.domain.usecase.ResetProgressUseCase
import com.lifesidequest.domain.usecase.SetReminderEnabledUseCase
import com.lifesidequest.domain.usecase.SetThemeModeUseCase
import com.lifesidequest.domain.usecase.UpdateUsernameUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SettingsUiState(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val username: String = "Adventurer",
    val reminderEnabled: Boolean = false,
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    observeThemeModeUseCase: ObserveThemeModeUseCase,
    observeUsernameUseCase: ObserveUsernameUseCase,
    observeReminderEnabledUseCase: ObserveReminderEnabledUseCase,
    private val setThemeModeUseCase: SetThemeModeUseCase,
    private val updateUsernameUseCase: UpdateUsernameUseCase,
    private val setReminderEnabledUseCase: SetReminderEnabledUseCase,
    private val resetProgressUseCase: ResetProgressUseCase,
    private val reminderScheduler: ReminderScheduler,
) : ViewModel() {

    val uiState: StateFlow<SettingsUiState> = combine(
        observeThemeModeUseCase(),
        observeUsernameUseCase(),
        observeReminderEnabledUseCase(),
    ) { themeMode, username, reminderEnabled ->
        SettingsUiState(
            themeMode = themeMode,
            username = username,
            reminderEnabled = reminderEnabled,
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        SettingsUiState(),
    )

    fun updateTheme(mode: ThemeMode) {
        viewModelScope.launch {
            setThemeModeUseCase(mode)
        }
    }

    fun updateUsername(name: String) {
        viewModelScope.launch {
            updateUsernameUseCase(name)
        }
    }

    fun updateReminder(enabled: Boolean) {
        viewModelScope.launch {
            setReminderEnabledUseCase(enabled)
            if (enabled) reminderScheduler.scheduleDailyReminder() else reminderScheduler.cancelDailyReminder()
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            resetProgressUseCase()
        }
    }
}
