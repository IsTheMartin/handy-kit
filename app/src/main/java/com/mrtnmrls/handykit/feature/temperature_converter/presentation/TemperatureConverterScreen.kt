package com.mrtnmrls.handykit.feature.temperature_converter.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.mrtnmrls.handykit.R
import com.mrtnmrls.handykit.feature.temperature_converter.domain.model.TemperatureUnit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TemperatureConverterScreen(
    viewModel: TemperatureConverterViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val toolTitle = stringResource(state.toolDetails?.name ?: R.string.app_name)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(text = toolTitle)
                },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = stringResource(R.string.navigate_back)
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(Color(0xFFF5F5F5))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(48.dp))

                Text(
                    text = stringResource(R.string.tool_temperature_converter_title),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Light,
                    color = Color(0xFF212121)
                )

                Spacer(modifier = Modifier.height(48.dp))

                // Input Section
                TemperatureInput(
                    value = state.inputValue,
                    unit = state.inputUnit,
                    onValueChange = viewModel::onInputValueChange,
                    onUnitChange = viewModel::onInputUnitChange
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Swap Button
                IconButton(
                    onClick = viewModel::swapUnits,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.SwapVert,
                        contentDescription = stringResource(R.string.tool_temperature_converter_swap_temperature),
                        tint = Color(0xFF757575)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                TemperatureOutput(
                    result = state.result,
                    unit = state.outputUnit,
                    onUnitChange = viewModel::onOutputUnitChange
                )
            }
        }
    }
}

@Composable
fun TemperatureInput(
    value: String,
    unit: TemperatureUnit,
    onValueChange: (String) -> Unit,
    onUnitChange: (TemperatureUnit) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF6200EE),
                    unfocusedBorderColor = Color(0xFFE0E0E0)
                ),
                textStyle = LocalTextStyle.current.copy(fontSize = 32.sp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            UnitSelector(
                selectedUnit = unit,
                onUnitChange = onUnitChange
            )
        }
    }
}

@Composable
fun TemperatureOutput(
    result: Double?,
    unit: TemperatureUnit,
    onUnitChange: (TemperatureUnit) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = result?.let { "%.2f".format(it) } ?: "---",
                fontSize = 32.sp,
                color = Color(0xFF212121),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            UnitSelector(
                selectedUnit = unit,
                onUnitChange = onUnitChange
            )
        }
    }
}

@Composable
fun UnitSelector(
    selectedUnit: TemperatureUnit,
    onUnitChange: (TemperatureUnit) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        TemperatureUnit.entries.forEach { unit ->
            FilterChip(
                selected = selectedUnit == unit,
                onClick = { onUnitChange(unit) },
                label = {
                    Text(
                        text = when (unit) {
                            TemperatureUnit.CELSIUS -> "°C"
                            TemperatureUnit.FAHRENHEIT -> "°F"
                            TemperatureUnit.KELVIN -> "K"
                        }
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFF6200EE),
                    selectedLabelColor = Color.White
                )
            )
        }
    }
}