package com.mrtnmrls.handykit.feature.dashboard.presentation.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolId
import com.mrtnmrls.handykit.feature.dashboard.presentation.component.ToolsGrid
import com.mrtnmrls.handykit.feature.dashboard.presentation.effect.ToolsDashboardEffect
import com.mrtnmrls.handykit.feature.dashboard.presentation.event.ToolDashboardEvent
import com.mrtnmrls.handykit.feature.dashboard.presentation.state.ToolsDashboardState
import com.mrtnmrls.handykit.feature.dashboard.presentation.state.ToolsDashboardUiState
import com.mrtnmrls.handykit.feature.dashboard.presentation.viewmodel.ToolsDashboardViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToolsDashboardScreen(
    viewModel: ToolsDashboardViewModel = hiltViewModel(),
    onNavigateToTool: (String) -> Unit,
    onNavigateBack: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onEvent(ToolDashboardEvent.LoadTools)
    }

    LaunchedEffect(key1 = state.effect) {
        when(val effect = state.effect) {
            is ToolsDashboardEffect.NavigateToTool -> onNavigateToTool(effect.toolId)
            else -> Unit
        }
        viewModel.onEvent(ToolDashboardEvent.ResetEffect)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(text = state.toolCategory?.name.orEmpty())
                },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        ScreenContent(
            modifier = Modifier.padding(paddingValues),
            state = state,
            onEvent = viewModel::onEvent
        )
    }
}

@Composable
private fun ScreenContent(
    modifier: Modifier = Modifier,
    state: ToolsDashboardState,
    onEvent: (ToolDashboardEvent) -> Unit
) {
    when (val uiState = state.uiState) {
        is ToolsDashboardUiState.Error -> ErrorView(
            modifier = modifier,
            state = uiState
        )
        ToolsDashboardUiState.Loading -> LoadingView(modifier = modifier)
        is ToolsDashboardUiState.SuccessfulContent -> SuccessfulContentView(
            modifier = modifier,
            state = uiState,
            onToolClick = { onEvent(ToolDashboardEvent.OnToolClick(it)) }
        )
    }
}

@Composable
private fun LoadingView(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorView(
    modifier: Modifier = Modifier,
    state: ToolsDashboardUiState.Error
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = state.message)
    }
}

@Composable
private fun SuccessfulContentView(
    modifier: Modifier = Modifier,
    state: ToolsDashboardUiState.SuccessfulContent,
    onToolClick: (String) -> Unit
) {
    ToolsGrid(
        modifier = modifier.fillMaxSize(),
        tools = state.tools,
        onToolClick = { onToolClick(it) },
    )
}