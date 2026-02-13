package com.lifesidequest.feature.character

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.lifesidequest.core.ui.AnimatedXpProgressBar
import com.lifesidequest.core.ui.LevelUpCelebrationOverlay

@Composable
fun CharacterRoute(viewModel: CharacterViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    CharacterScreen(uiState = uiState)
}

@Composable
fun CharacterScreen(uiState: CharacterUiState) {
    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF0F1418), Color(0xFF123D48), Color(0xFF1F7A5A))
                    )
                ),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text(
                    text = "Character",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White,
                )
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(8.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f)),
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(text = uiState.character.avatar, style = MaterialTheme.typography.headlineLarge)
                        Text(text = uiState.character.name, style = MaterialTheme.typography.titleLarge)
                        Text(text = "Level ${uiState.character.level}", style = MaterialTheme.typography.titleMedium)
                        AnimatedXpProgressBar(
                            currentXp = uiState.character.currentXp,
                            requiredXp = uiState.requiredXp,
                            modifier = Modifier.padding(top = 8.dp),
                        )
                    }
                }
            }

            item {
                Text(
                    text = "Skill Unlock Preview",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                )
            }

            items(skillMilestones(uiState.character.level)) { skill ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(text = skill.name, style = MaterialTheme.typography.titleMedium)
                        Text(text = skill.description, style = MaterialTheme.typography.bodyMedium)
                        Text(
                            text = if (skill.unlocked) "Unlocked" else "Unlocks at level ${skill.requiredLevel}",
                            color = if (skill.unlocked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                            style = MaterialTheme.typography.labelMedium,
                        )
                    }
                }
            }
        }

        LevelUpCelebrationOverlay(
            visible = uiState.showLevelUp,
            level = uiState.character.level,
        )
    }
}

private data class SkillMilestone(
    val name: String,
    val description: String,
    val requiredLevel: Int,
    val unlocked: Boolean,
)

private fun skillMilestones(currentLevel: Int): List<SkillMilestone> {
    val all = listOf(
        SkillMilestone("Focus Aura", "Boost concentration sessions", 2, false),
        SkillMilestone("Momentum Chain", "Increase streak resilience", 5, false),
        SkillMilestone("Legendary Discipline", "Master high difficulty quests", 10, false),
    )
    return all.map { it.copy(unlocked = currentLevel >= it.requiredLevel) }
}
