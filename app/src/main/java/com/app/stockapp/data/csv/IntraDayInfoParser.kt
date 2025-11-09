package com.app.stockapp.data.csv

import com.app.stockapp.data.remote.dto.InfraDayInfoDto
import com.app.stockapp.domain.model.InfraDayInfo
import com.opencsv.CSVReader
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.InputStream
import java.io.InputStreamReader
import javax.inject.Inject
import javax.inject.Singleton
import com.app.stockapp.data.mappers.toInfraDayInfo
import java.time.LocalDate


@Singleton
class IntraDayInfoParser @Inject constructor() : CsvParser<InfraDayInfo> {

    override suspend fun parse(stream: InputStream): List<InfraDayInfo> {
        val csvReader = CSVReader(InputStreamReader(stream))
        return withContext(Dispatchers.IO) {
            csvReader.readAll().drop(1).mapNotNull { line ->
                val timeStamp = line.getOrNull(0) ?: return@mapNotNull null
                val close = line.getOrNull(4) ?: return@mapNotNull null
                val dto = InfraDayInfoDto(
                    timestamp = timeStamp,
                    close = close.toDouble()
                )
                dto.toInfraDayInfo()
            }.filter {
                it.timestamp.dayOfMonth == LocalDate.now().minusDays(1).dayOfMonth
            }.sortedBy {
                it.timestamp.hour
            }.also {
                csvReader.close()
            }
        }
    }

}