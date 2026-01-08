package com.mrtnmrls.handykit.feature.dashboard.data.datasource

import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategoryType
import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategory
import javax.inject.Inject

class LocalToolCategoriesDataSource @Inject constructor() {

    fun getAllCategories(): List<ToolCategory> {
        return listOf(
            ToolCategory(
                id = "sensors",
                name = "Sensors",
                description = "Sensor tools",
                icon = "sensor",
                type = ToolCategoryType.SENSOR
            ),
            ToolCategory(
                id = "calculators",
                name = "Calculators",
                description = "Calculator tools",
                icon = "calculator",
                type = ToolCategoryType.CALCULATOR
            ),
            ToolCategory(
                id = "raffle",
                name = "Raffle",
                description = "Raffle tools",
                icon = "raffle",
                type = ToolCategoryType.RAFFLE
            )
        )
    }
}