package com.app.stockapp.domain.repository

import com.app.stockapp.domain.model.CompanyInfo
import com.app.stockapp.domain.model.CompanyListing
import com.app.stockapp.domain.model.InfraDayInfo
import com.app.stockapp.utils.Resource
import kotlinx.coroutines.flow.Flow

interface StockRepository {

    suspend fun getCompanyListings(
        fetchFromRemote: Boolean,
        query: String
    ): Flow<Resource<List<CompanyListing>>>

    suspend fun getIntraDayInfo(symbol: String): Resource<List<InfraDayInfo>>

    suspend fun getCompanyInfo(symbol: String): Resource<CompanyInfo>

}