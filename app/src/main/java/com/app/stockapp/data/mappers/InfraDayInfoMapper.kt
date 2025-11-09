package com.app.stockapp.data.mappers

import com.app.stockapp.data.remote.dto.InfraDayInfoDto
import com.app.stockapp.domain.model.InfraDayInfo
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

fun InfraDayInfoDto.toInfraDayInfo(): InfraDayInfo {
    val pattern = "yyyy-MM-dd HH:mm:ss"
    val formatter = DateTimeFormatter.ofPattern(pattern, Locale.getDefault())
    val localDateTime = LocalDateTime.parse(timestamp, formatter)
    return InfraDayInfo(
        timestamp = localDateTime,
        close = close
    )
}