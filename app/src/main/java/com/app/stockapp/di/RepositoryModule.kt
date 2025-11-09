package com.app.stockapp.di

import com.app.stockapp.data.csv.CompanyListingParser
import com.app.stockapp.data.csv.CsvParser
import com.app.stockapp.data.csv.IntraDayInfoParser
import com.app.stockapp.data.repository.StockRepositoryImpl
import com.app.stockapp.domain.model.CompanyListing
import com.app.stockapp.domain.model.InfraDayInfo
import com.app.stockapp.domain.repository.StockRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindCompanyListingParser(
        companyListingParser: CompanyListingParser
    ): CsvParser<CompanyListing>

    @Binds
    @Singleton
    abstract fun bindIntraDayParser(
        intraDayInfoParser: IntraDayInfoParser
    ): CsvParser<InfraDayInfo>

    @Binds
    @Singleton
    abstract fun bindStockRepository(
        stockRepositoryImpl: StockRepositoryImpl
    ): StockRepository

}