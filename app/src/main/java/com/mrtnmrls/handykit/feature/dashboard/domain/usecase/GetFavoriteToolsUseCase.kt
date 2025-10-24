package com.mrtnmrls.handykit.feature.dashboard.domain.usecase

import com.mrtnmrls.handykit.feature.dashboard.domain.model.Tool
import com.mrtnmrls.handykit.feature.dashboard.domain.repository.ToolsRepository
import javax.inject.Inject

class GetFavoriteToolsUseCase @Inject constructor(
    private val repository: ToolsRepository
) {
    suspend operator fun invoke(): List<Tool> {
        return repository.getFavoriteTools()
    }
}