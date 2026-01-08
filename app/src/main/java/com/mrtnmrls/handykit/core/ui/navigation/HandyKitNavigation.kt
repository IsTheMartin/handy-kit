package com.mrtnmrls.handykit.core.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Construction
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavOptions
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.mrtnmrls.handykit.feature.bubble_level.presentation.screen.BubbleLevelScreen
import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategory
import com.mrtnmrls.handykit.feature.dashboard.presentation.screen.ToolCategoriesDashboardScreen
import com.mrtnmrls.handykit.feature.dashboard.presentation.screen.ToolsDashboardScreen
import com.mrtnmrls.handykit.feature.dice.presentation.DiceScreen
import com.mrtnmrls.handykit.feature.light_meter.presentation.LightMeterScreen
import com.mrtnmrls.handykit.feature.temperature_converter.presentation.TemperatureConverterScreen

@Composable
fun HandyKitNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavigationRoutes.ToolCategoriesDashboard
    ) {
        composable<NavigationRoutes.ToolCategoriesDashboard> {
            ToolCategoriesDashboardScreen(
                onNavigateToCategory = { toolCategory ->
                    navController.navigate(
                        route = NavigationRoutes.ToolsDashboard(toolCategory.id)
                    )
                }
            )
        }

        composable<NavigationRoutes.ToolsDashboard> { backStackEntry ->
            ToolsDashboardScreen(
                onNavigateToTool = { toolId ->
                    navController.navigate(
                        route = NavigationRoutes.getToolRouteById(toolId),
                    )
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<NavigationRoutes.LightMeter> {
            LightMeterScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<NavigationRoutes.TemperatureConverter> {
            TemperatureConverterScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<NavigationRoutes.Dice> {
            DiceScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

// Temporary placeholder screen for unimplemented features
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaceholderScreen(
    title: String,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.Construction,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "$title - En construcción",
                    style = MaterialTheme.typography.headlineSmall
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Esta función será implementada próximamente",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
