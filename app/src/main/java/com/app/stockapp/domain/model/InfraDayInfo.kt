package com.app.stockapp.domain.model

import java.time.LocalDateTime

data class InfraDayInfo(
    val timestamp: LocalDateTime,
    val close: Double
)