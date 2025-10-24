package com.mrtnmrls.handykit.feature.dashboard.domain.usecase

import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategory
import com.mrtnmrls.handykit.feature.dashboard.domain.repository.ToolCategoriesRepository
import javax.inject.Inject

class GetToolCategoryByIdUseCase @Inject constructor(
    private val repository: ToolCategoriesRepository
) {
    operator fun invoke(id: String): ToolCategory {
        return repository.getToolCategoryById(id)
    }
}
