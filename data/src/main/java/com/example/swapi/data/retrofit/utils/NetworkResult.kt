package com.example.swapi.data.retrofit.utils

sealed class NetworkResult<T> (
    val data: T? = null
) {
    class Success<T>(data: T?) : NetworkResult<T>(data)
    class Error<T>(val message: String, data: T?) : NetworkResult<T>(data)
    class Loading<T>() : NetworkResult<T>()
}