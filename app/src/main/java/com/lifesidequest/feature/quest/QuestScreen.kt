package com.lifesidequest.feature.quest

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.lifesidequest.domain.model.Quest

@Composable
fun QuestRoute(viewModel: QuestViewModel = hiltViewModel()) {
    val quests by viewModel.quests.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.events.collect { snackbarHostState.showSnackbar(it) }
    }

    QuestScreen(
        quests = quests,
        snackbarHostState = snackbarHostState,
        xpForDifficulty = viewModel::xpFor,
        onSaveQuest = viewModel::saveQuest,
        onCompleteQuest = viewModel::completeQuest,
        onDeleteQuest = viewModel::deleteQuest,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuestScreen(
    quests: List<Quest>,
    snackbarHostState: SnackbarHostState,
    xpForDifficulty: (Int) -> Int,
    onSaveQuest: (QuestFormState) -> Unit,
    onCompleteQuest: (Long) -> Unit,
    onDeleteQuest: (Long) -> Unit,
) {
    var showDialog by remember { mutableStateOf(false) }
    var editingQuest by remember { mutableStateOf<Quest?>(null) }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                editingQuest = null
                showDialog = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Add quest")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            Text(
                text = "Quest Management",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(16.dp),
            )
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                items(quests, key = { it.id }) { quest ->
                    QuestItemCard(
                        quest = quest,
                        onComplete = { onCompleteQuest(quest.id) },
                        onEdit = {
                            editingQuest = quest
                            showDialog = true
                        },
                        onDelete = { onDeleteQuest(quest.id) },
                    )
                }
            }
        }
    }

    if (showDialog) {
        QuestFormDialog(
            initialQuest = editingQuest,
            xpForDifficulty = xpForDifficulty,
            onDismiss = { showDialog = false },
            onSave = {
                onSaveQuest(it)
                showDialog = false
            },
        )
    }
}

@Composable
private fun QuestItemCard(
    quest: Quest,
    onComplete: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = quest.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(text = quest.description, style = MaterialTheme.typography.bodyMedium)
                Text(
                    text = "Difficulty ${quest.difficulty} • ${quest.xpReward} XP",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            Row {
                IconButton(onClick = onComplete, enabled = !quest.isCompleted) {
                    Icon(Icons.Default.Check, contentDescription = "Complete")
                }
                IconButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit")
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun QuestFormDialog(
    initialQuest: Quest?,
    xpForDifficulty: (Int) -> Int,
    onDismiss: () -> Unit,
    onSave: (QuestFormState) -> Unit,
) {
    var title by remember(initialQuest?.id) { mutableStateOf(initialQuest?.title.orEmpty()) }
    var description by remember(initialQuest?.id) { mutableStateOf(initialQuest?.description.orEmpty()) }
    var difficulty by remember(initialQuest?.id) { mutableStateOf(initialQuest?.difficulty ?: 1) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (initialQuest == null) "Create Quest" else "Edit Quest")
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    modifier = Modifier.fillMaxWidth(),
                )
                Text("Difficulty", style = MaterialTheme.typography.titleSmall)
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    (1..3).forEachIndexed { index, value ->
                        SegmentedButton(
                            selected = difficulty == value,
                            onClick = { difficulty = value },
                            shape = SegmentedButtonDefaults.itemShape(index = index, count = 3),
                            label = { Text("$value") },
                        )
                    }
                }
                Text("XP Reward: ${xpForDifficulty(difficulty)}", color = MaterialTheme.colorScheme.primary)
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSave(
                        QuestFormState(
                            id = initialQuest?.id,
                            title = title,
                            description = description,
                            difficulty = difficulty,
                        )
                    )
                },
                enabled = title.isNotBlank(),
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
