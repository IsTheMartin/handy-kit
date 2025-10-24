package com.mrtnmrls.handykit.feature.dashboard.domain.usecase

import com.mrtnmrls.handykit.feature.dashboard.domain.model.Tool
import com.mrtnmrls.handykit.feature.dashboard.domain.repository.ToolsRepository
import javax.inject.Inject

class GetToolsByCategoryUseCase @Inject constructor(
    private val repository: ToolsRepository
) {
    suspend operator fun invoke(toolCategoryId: String): List<Tool> {
        return repository.getToolsByCategory(toolCategoryId)
    }
}