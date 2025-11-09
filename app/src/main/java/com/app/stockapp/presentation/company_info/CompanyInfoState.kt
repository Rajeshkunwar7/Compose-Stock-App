package com.app.stockapp.presentation.company_info

import com.app.stockapp.domain.model.CompanyInfo
import com.app.stockapp.domain.model.InfraDayInfo

data class CompanyInfoState(
    val stockInfo: List<InfraDayInfo> = emptyList(),
    val company: CompanyInfo? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)