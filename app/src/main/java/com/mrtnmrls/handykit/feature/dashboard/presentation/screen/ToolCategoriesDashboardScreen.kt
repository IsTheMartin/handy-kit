package com.mrtnmrls.handykit.feature.dashboard.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategory
import com.mrtnmrls.handykit.feature.dashboard.presentation.effect.ToolCategoriesDashboardEffect
import com.mrtnmrls.handykit.feature.dashboard.presentation.event.ToolCategoriesDashboardEvent
import com.mrtnmrls.handykit.feature.dashboard.presentation.state.ToolCategoriesDashboardState
import com.mrtnmrls.handykit.feature.dashboard.presentation.state.ToolCategoriesDashboardUiState
import com.mrtnmrls.handykit.feature.dashboard.presentation.viewmodel.ToolCategoriesDashboardViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToolCategoriesDashboardScreen(
    modifier: Modifier = Modifier,
    viewModel: ToolCategoriesDashboardViewModel = hiltViewModel(),
    onNavigateToCategory: (ToolCategory) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = Unit) {
        viewModel.onEvent(ToolCategoriesDashboardEvent.LoadCategories)
    }

    LaunchedEffect(key1 = state.effect) {
        when(val effect = state.effect) {
            is ToolCategoriesDashboardEffect.OnToolCategoryClick -> {
                onNavigateToCategory(effect.toolCategory)
                viewModel.onEvent(ToolCategoriesDashboardEvent.ResetEffect)
            }
            else -> Unit
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = "HandyKit") }
            )
        }
    ) { paddingValues ->
        ScreenContentView(
            modifier = modifier.padding(paddingValues),
            state = state,
            onEvent = viewModel::onEvent
        )
    }
}

@Composable
private fun ScreenContentView(
    modifier: Modifier = Modifier,
    state: ToolCategoriesDashboardState,
    onEvent: (ToolCategoriesDashboardEvent) -> Unit
) {
    when (val uiState = state.uiState) {
        is ToolCategoriesDashboardUiState.Error -> ErrorView(modifier = modifier)
        ToolCategoriesDashboardUiState.Loading -> LoadingView(modifier = modifier)
        is ToolCategoriesDashboardUiState.Success -> SuccessfulView(
            modifier = modifier,
            uiState = uiState,
            onEvent = onEvent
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
private fun ErrorView(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Error")
    }
}

@Composable
private fun SuccessfulView(
    modifier: Modifier = Modifier,
    uiState: ToolCategoriesDashboardUiState.Success,
    onEvent: (ToolCategoriesDashboardEvent) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier.fillMaxSize()
    ) {
        items(uiState.toolCategories) { category ->
            ToolCategoryCard(
                toolCategory = category,
                onClick = { onEvent(ToolCategoriesDashboardEvent.OnCategoryClick(category)) }
            )
        }
    }
}

@Composable
fun ToolCategoryCard(
    modifier: Modifier = Modifier,
    toolCategory: ToolCategory,
    onClick: () -> Unit
) {
    ElevatedCard(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1f),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = getToolIcon(toolCategory.icon),
                    contentDescription = toolCategory.name,
                    modifier = Modifier.size(48.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = toolCategory.name,
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = toolCategory.description,
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun getToolIcon(iconName: String): ImageVector {
    return when (iconName) {
        "sensor" -> Icons.Default.Sensors
        "calculator" -> Icons.Default.Calculate
        else -> Icons.Default.Build
    }
}