package com.mrtnmrls.handykit.feature.dashboard.domain.usecase

import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategory
import com.mrtnmrls.handykit.feature.dashboard.domain.repository.ToolCategoriesRepository
import javax.inject.Inject

class GetToolCategoriesUseCase @Inject constructor(
    private val repository: ToolCategoriesRepository
) {

    operator fun invoke(): List<ToolCategory> {
        return repository.getAllToolCategories()
    }

}