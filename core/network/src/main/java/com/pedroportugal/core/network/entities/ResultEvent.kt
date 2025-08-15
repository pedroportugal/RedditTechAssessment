package com.pedroportugal.core.network.entities

sealed interface ResultEvent<out T> {

    data object Loading : ResultEvent<Nothing>

    sealed interface Result<out T> : ResultEvent<T>

    data class Success<out T>(val data: T) : Result<T>

    data class Error(val reason: ErrorReason) : Result<Nothing>
}