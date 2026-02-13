package com.lifesidequest.feature.dashboard

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.lifesidequest.core.ui.AnimatedXpProgressBar
import com.lifesidequest.core.ui.LevelUpCelebrationOverlay
import com.lifesidequest.core.ui.StatChips
import com.lifesidequest.domain.model.Quest

@Composable
fun DashboardRoute(
    onNavigateToQuest: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.events.collect { message ->
            snackState.showSnackbar(message)
        }
    }

    DashboardScreen(
        state = uiState,
        onCompleteQuest = viewModel::completeQuest,
        onAddQuest = onNavigateToQuest,
        snackState = snackState,
    )
}

@Composable
fun DashboardScreen(
    state: DashboardUiState,
    onCompleteQuest: (Long) -> Unit,
    onAddQuest: () -> Unit,
    snackState: SnackbarHostState,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            snackbarHost = { SnackbarHost(snackState) },
            floatingActionButton = {
                FloatingActionButton(onClick = onAddQuest) {
                    Icon(Icons.Default.Add, contentDescription = "Add quest")
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFF123D48), Color(0xFF1F7A5A), Color(0xFFFDF8EF))
                        )
                    )
                    .padding(innerPadding)
            ) {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                item {
                    Text(
                        text = "Hero Dashboard",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                    )
                }
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f)
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = state.character.avatar,
                                    style = MaterialTheme.typography.headlineLarge,
                                )
                                Column(modifier = Modifier.padding(start = 12.dp)) {
                                    Text(
                                        text = state.character.name,
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                    )
                                    Text(
                                        text = "Level ${state.character.level}",
                                        style = MaterialTheme.typography.bodyLarge,
                                    )
                                }
                            }
                            AnimatedXpProgressBar(
                                currentXp = state.character.currentXp,
                                requiredXp = state.requiredXp,
                                modifier = Modifier.padding(top = 12.dp),
                            )
                            StatChips(
                                streak = state.streak,
                                totalQuests = state.totalQuests,
                            )
                        }
                    }
                }

                item {
                    Text(
                        text = "Today's Quests",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                    )
                }

                if (state.dailyQuests.isEmpty()) {
                    item {
                        Text(
                            text = "No quests for today yet. Tap + to create one.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White,
                        )
                    }
                } else {
                    items(state.dailyQuests, key = { it.id }) { quest ->
                        DashboardQuestCard(
                            quest = quest,
                            highlighted = state.highlightedQuestId == quest.id,
                            onComplete = { onCompleteQuest(quest.id) },
                        )
                    }
                }
            }
        }

        LevelUpCelebrationOverlay(
            visible = state.showLevelUp,
            level = state.levelUpLevel,
        )
    }
}

@Composable
private fun DashboardQuestCard(
    quest: Quest,
    highlighted: Boolean,
    onComplete: () -> Unit,
) {
    val scale by animateFloatAsState(
        targetValue = if (highlighted) 1.04f else 1f,
        animationSpec = tween(300),
        label = "questBounce",
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = quest.title, style = MaterialTheme.typography.titleMedium)
                Text(text = quest.description, style = MaterialTheme.typography.bodyMedium)
                Text(
                    text = "Difficulty ${quest.difficulty} • ${quest.xpReward} XP",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            IconButton(onClick = onComplete, enabled = !quest.isCompleted) {
                Icon(
                    imageVector = if (quest.isCompleted) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                    contentDescription = "Complete quest",
                    tint = if (quest.isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.size(28.dp),
                )
            }
        }
    }
}

