package com.app.stockapp.data.repository

import android.util.Log
import com.app.stockapp.data.csv.CsvParser
import com.app.stockapp.data.csv.IntraDayInfoParser
import com.app.stockapp.data.local.StockDatabase
import com.app.stockapp.data.mappers.toCompanyInfo
import com.app.stockapp.data.mappers.toCompanyListing
import com.app.stockapp.data.mappers.toCompanyListingEntity
import com.app.stockapp.data.remote.dto.CompanyInfoDto
import com.app.stockapp.data.remote.dto.StockApi
import com.app.stockapp.domain.model.CompanyInfo
import com.app.stockapp.domain.model.CompanyListing
import com.app.stockapp.domain.model.InfraDayInfo
import com.app.stockapp.domain.repository.StockRepository
import com.app.stockapp.utils.Resource
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException
import retrofit2.HttpException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StockRepositoryImpl @Inject constructor(
    private val api: StockApi,
    db: StockDatabase,
    private val companyListingParser: CsvParser<CompanyListing>,
    private val intraDayInfoParser: IntraDayInfoParser
) :
    StockRepository {
    private val dao = db.dao
    override suspend fun getCompanyListings(
        fetchFromRemote: Boolean,
        query: String
    ): Flow<Resource<List<CompanyListing>>> {
        return flow {
            emit(Resource.Loading(true))
            val localListing = dao.searchCompanyListing(query)
            emit(
                Resource.Success(
                    data = localListing.map { it.toCompanyListing() }
                ),
            )

            val isDbEmpty = localListing.isEmpty() && query.isBlank()
            val shouldLoadFromCache = !isDbEmpty && !fetchFromRemote
            if (shouldLoadFromCache) {
                emit(Resource.Loading(false))
                return@flow
            }

            val remoteListing = try {
                val response = api.getListings()
                companyListingParser.parse(response.byteStream())
            } catch (e: IOException) {
                e.printStackTrace()
                emit(Resource.Error("Couldn't load data"))
                null
            } catch (e: HttpException) {
                e.printStackTrace()
                emit(Resource.Error("Couldn't load data"))
                null
            }

            remoteListing?.let { listings ->
                dao.clearCompanyListing()
                dao.insertCompanyListing(listings.map { it.toCompanyListingEntity() })
                emit(
                    Resource.Success(
                        data = dao.searchCompanyListing("").map { it.toCompanyListing() }
                    )
                )
                emit(Resource.Loading(false))
            }

        }
    }

    override suspend fun getIntraDayInfo(symbol: String): Resource<List<InfraDayInfo>> {
        return try {
            val response = api.getIntraDayInfo(symbol)
            val results = intraDayInfoParser.parse(response.byteStream())
            Resource.Success(data = results)
        } catch (e: IOException) {
            e.printStackTrace()
            Resource.Error("Couldn't load data IOException")
        } catch (e: HttpException) {
            e.printStackTrace()
            Resource.Error("Couldn't load data HttpException")
        }
    }

    override suspend fun getCompanyInfo(symbol: String): Resource<CompanyInfo> {
        return try {
            val response = api.getCompanyInfo(symbol)
            val jsonString = response.string().trim()

            if (jsonString.isEmpty()) return Resource.Error("Empty response from API")

            val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
            val adapter = moshi.adapter(CompanyInfoDto::class.java)

            val company = try {
                adapter.fromJson(jsonString)
            } catch (e: Exception) {
                e.printStackTrace()
                null
            }

            if (company == null) return Resource.Error("Failed to parse API response")

            Log.d("API_PARSED", company.toString())
            Resource.Success(data = company.toCompanyInfo())

        } catch (e: IOException) {
            e.printStackTrace()
            Resource.Error("Network error")
        } catch (e: HttpException) {
            e.printStackTrace()
            Resource.Error("Server error")
        }
    }



}