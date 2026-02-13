package com.lifesidequest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.lifesidequest.core.theme.LifeSideQuestTheme
import com.lifesidequest.navigation.AppStateViewModel
import com.lifesidequest.navigation.LifeSideQuestNavHost
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LifeSideQuestAppContent()
        }
    }
}

@Composable
private fun LifeSideQuestAppContent(
    viewModel: AppStateViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    LifeSideQuestTheme(themeMode = uiState.themeMode) {
        if (!uiState.isReady) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LifeSideQuestNavHost(onboardingCompleted = uiState.onboardingCompleted)
        }
    }
}
