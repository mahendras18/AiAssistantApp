package com.example.aiassistantapp.ui

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aiassistantapp.viewmodel.AppMode
import com.example.aiassistantapp.viewmodel.AssistantViewModel
import com.example.aiassistantapp.viewmodel.WebSearchProvider

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: AssistantViewModel, context: Context) {
    val currentMode by viewModel.currentMode
    val selectedProvider by viewModel.selectedWebProvider

    // If we're on the Home Screen, don't show the Scaffold/AppBar
    if (currentMode == AppMode.HOME) {
        HomeScreen(viewModel = viewModel)
    } else {
        // Voice or Text Mode - show a Scaffold with a Back button
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = if (currentMode == AppMode.VOICE) "Voice Mode" else "Text Mode",
                            fontWeight = FontWeight.Bold
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = { viewModel.switchMode(AppMode.HOME) }) {
                            Icon(
                                imageVector = Icons.Filled.ArrowBack,
                                contentDescription = "Back to Home"
                            )
                        }
                    },
                    actions = {
                        // Pill-shaped clickable text that cycles through all three providers
                        val providerLabel = when (selectedProvider) {
                            WebSearchProvider.EXA_AI       -> "Exa AI"
                            WebSearchProvider.GROQ_COMPOUND -> "Groq Compound"
                            WebSearchProvider.DUCK_DUCK_GO  -> "DuckDuckGo"
                        }

                        Box(
                            modifier = Modifier
                                .padding(end = 12.dp)
                                .clip(RoundedCornerShape(50))
                                .background(MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.12f))
                                .clickable {
                                    val next = when (selectedProvider) {
                                        WebSearchProvider.EXA_AI        -> WebSearchProvider.GROQ_COMPOUND
                                        WebSearchProvider.GROQ_COMPOUND -> WebSearchProvider.DUCK_DUCK_GO
                                        WebSearchProvider.DUCK_DUCK_GO  -> WebSearchProvider.EXA_AI
                                    }
                                    viewModel.setWebSearchProvider(next)
                                }
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = providerLabel,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                when (currentMode) {
                    AppMode.VOICE -> VoiceModeScreen(viewModel = viewModel, context = context)
                    AppMode.TEXT -> TextModeScreen(viewModel = viewModel)
                    else -> {}
                }
            }
        }
    }
}
