package com.app.stockapp.presentation.company_listing

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.stockapp.domain.repository.StockRepository
import com.app.stockapp.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CompanyListingViewModel @Inject constructor(
    private val repository: StockRepository
) : ViewModel() {

    var state by mutableStateOf(CompanyListingState())

    private var searchJob: Job? = null

    init {
        getCompanyListing()
    }

    fun onEvents(event: CompanyListingEvents) {
        when (event) {
            CompanyListingEvents.Refresh -> {
                getCompanyListing(isFromRemoteView = true)
            }

            is CompanyListingEvents.onSearchQueryChange -> {
                state = state.copy(searchQuery = event.query)
                searchJob?.cancel()
                searchJob = viewModelScope.launch {
                    delay(500L)
                    getCompanyListing()
                }
            }
        }
    }

    private fun getCompanyListing(
        query: String = state.searchQuery.lowercase(),
        isFromRemoteView: Boolean = false
    ) {
        viewModelScope.launch {
            repository.getCompanyListings(query = query, fetchFromRemote = isFromRemoteView)
                .collect { result ->

                    when (result) {
                        is Resource.Error<*> -> Unit

                        is Resource.Loading<*> -> {
                            state = state.copy(isLoading = true)
                        }

                        is Resource.Success<*> -> {
                            result.data?.let { listing ->
                                state = state.copy(companies = listing, isLoading = false)
                            }
                        }
                    }

                }
        }
    }

}