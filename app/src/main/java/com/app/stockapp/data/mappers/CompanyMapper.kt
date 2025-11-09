package com.app.stockapp.data.mappers

import com.app.stockapp.data.local.CompanyListingEntity
import com.app.stockapp.data.remote.dto.CompanyInfoDto
import com.app.stockapp.domain.model.CompanyInfo
import com.app.stockapp.domain.model.CompanyListing

fun CompanyListingEntity.toCompanyListing(): CompanyListing {
    return CompanyListing(
        name = name,
        symbol = symbol,
        exchange = exchange
    )
}


fun CompanyListing.toCompanyListingEntity(): CompanyListingEntity {
    return CompanyListingEntity(
        name = name,
        symbol = symbol,
        exchange = exchange
    )
}

fun CompanyInfoDto.toCompanyInfo(): CompanyInfo {
    return CompanyInfo(
        symbol = symbol ?: "",
        name = name ?: "",
        description = description ?: "",
        industry = industry ?: "",
        country = country ?: ""
    )
}