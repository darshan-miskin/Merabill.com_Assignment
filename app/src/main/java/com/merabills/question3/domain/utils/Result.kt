package com.merabills.question3.domain.utils

sealed interface Result<out T> {
    object Loading : Result<Nothing>
    data class Success<T>(val data: T) : Result<T>
    data class Error(
        val message: String,
        val exception: Throwable? = null,
        val code: String? = null
    ) : Result<Nothing>
}