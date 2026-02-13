package com.lifesidequest.feature.quest

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lifesidequest.domain.model.Quest
import com.lifesidequest.domain.usecase.AddQuestUseCase
import com.lifesidequest.domain.usecase.CalculateXpUseCase
import com.lifesidequest.domain.usecase.CompleteQuestUseCase
import com.lifesidequest.domain.usecase.DeleteQuestUseCase
import com.lifesidequest.domain.usecase.ObserveAllQuestsUseCase
import com.lifesidequest.domain.usecase.UpdateQuestUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class QuestFormState(
    val id: Long? = null,
    val title: String = "",
    val description: String = "",
    val difficulty: Int = 1,
)

@HiltViewModel
class QuestViewModel @Inject constructor(
    observeAllQuestsUseCase: ObserveAllQuestsUseCase,
    private val addQuestUseCase: AddQuestUseCase,
    private val updateQuestUseCase: UpdateQuestUseCase,
    private val deleteQuestUseCase: DeleteQuestUseCase,
    private val completeQuestUseCase: CompleteQuestUseCase,
    private val calculateXpUseCase: CalculateXpUseCase,
) : ViewModel() {

    val quests: StateFlow<List<Quest>> = observeAllQuestsUseCase()
        .map { list -> list.sortedWith(compareBy({ it.isCompleted }, { -it.createdDate })) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _events = MutableSharedFlow<String>()
    val events = _events.asSharedFlow()

    fun xpFor(difficulty: Int): Int = calculateXpUseCase(difficulty)

    fun saveQuest(formState: QuestFormState) {
        viewModelScope.launch {
            if (formState.id == null) {
                addQuestUseCase(
                    title = formState.title,
                    description = formState.description,
                    difficulty = formState.difficulty,
                )
                _events.emit("Quest created")
            } else {
                val target = quests.value.firstOrNull { it.id == formState.id } ?: return@launch
                updateQuestUseCase(
                    target.copy(
                        title = formState.title,
                        description = formState.description,
                        difficulty = formState.difficulty,
                    )
                )
                _events.emit("Quest updated")
            }
        }
    }

    fun completeQuest(questId: Long) {
        viewModelScope.launch {
            completeQuestUseCase(questId)
            _events.emit("Quest completed")
        }
    }

    fun deleteQuest(questId: Long) {
        viewModelScope.launch {
            deleteQuestUseCase(questId)
            _events.emit("Quest deleted")
        }
    }
}
