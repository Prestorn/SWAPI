package com.example.swapi.data.retrofit.utils

import retrofit2.Response

abstract class BaseApiResponse {

    suspend fun <T> safeApiCall(apiCall: suspend () -> Response<T>): NetworkResult<T> {
        return try {
            val response = apiCall()
            if (response.isSuccessful) {
                val body = response.body()
                body?.let {
                    NetworkResult.Success(data = it)
                } ?: makeErrorMessage("Body is null")
            } else {
                makeErrorMessage("${response.code()}, ${response.message()}")
            }
        } catch (e: Exception) {
            makeErrorMessage(e.message ?: "Unknown error")
        }
    }

    private fun <T> makeErrorMessage(message: String) = NetworkResult.Error<T>(message = "Api call failed: $message", data = null)
}