package com.mrtnmrls.handykit.feature.dashboard.domain.usecase

import com.mrtnmrls.handykit.feature.dashboard.domain.repository.ToolsRepository
import javax.inject.Inject

class GetToolByIdUseCase @Inject constructor(
    private val repository: ToolsRepository
) {
    suspend operator fun invoke(id: String) = repository.getToolById(id)
}