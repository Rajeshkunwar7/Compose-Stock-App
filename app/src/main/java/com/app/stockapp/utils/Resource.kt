package com.app.stockapp.utils

sealed class Resource<T>(
    val data: T? = null,
    val message: String? = null,
    val loading: Boolean = false
) {
    class Success<T>(message: String = "", data: T?) : Resource<T>(data, message)
    class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)
    class Loading<T>(isLoading: Boolean = true) : Resource<T>(null, null, isLoading)
}