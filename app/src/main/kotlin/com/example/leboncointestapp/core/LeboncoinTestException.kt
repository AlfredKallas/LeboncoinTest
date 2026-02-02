package com.example.leboncointestapp.core

sealed class LeboncoinTestException(open val errorMessage: String): Throwable(errorMessage){
    data class BadRequestException(override val errorMessage: String) : LeboncoinTestException(errorMessage)
    data class UnauthorizedException(override val errorMessage: String) : LeboncoinTestException(errorMessage)
    data class InternalServerErrorException(override val errorMessage: String) : LeboncoinTestException(errorMessage)
    data class ForbiddenException(override val errorMessage: String) : LeboncoinTestException(errorMessage)
    data class NotFoundException(override val errorMessage: String) : LeboncoinTestException(errorMessage)
    data class UnknownErrorException(override val errorMessage: String) : LeboncoinTestException(errorMessage)
    data class NetworkConnectionException(override val errorMessage: String) : LeboncoinTestException(errorMessage)
    data class NoLocalStorageException(override val errorMessage: String) : LeboncoinTestException(errorMessage)
    data class TimeoutErrorException(override val errorMessage: String) : LeboncoinTestException(errorMessage)
    data class IllegalStateErrorException(override val errorMessage: String) : LeboncoinTestException(errorMessage)
    data class UnknownHostErrorException(override val errorMessage: String) : LeboncoinTestException(errorMessage)
    data class JsonParsingErrorException(override val errorMessage: String) : LeboncoinTestException(errorMessage)
}