package com.example.leboncointestapp.core.network

import com.example.leboncointestapp.core.LeboncoinTestException
import com.example.leboncointestapp.utils.safeRunSuspend
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.network.sockets.ConnectTimeoutException
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.request.request
import io.ktor.http.HttpStatusCode
import io.ktor.http.isSuccess
import io.ktor.serialization.JsonConvertException
import io.ktor.util.network.UnresolvedAddressException
import io.ktor.util.reflect.TypeInfo
import io.ktor.util.reflect.typeInfo
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.io.IOException
import kotlinx.serialization.SerializationException
import kotlin.coroutines.cancellation.CancellationException


class NetworkClient(
    private val dispatcher: CoroutineDispatcher,
    private val appConfig: AppConfig,
    private val httpClient: HttpClient
) {

    suspend inline fun <reified T : Any> performSuspendedNetworkCall(serviceType: ServiceType<T>): Result<T> {
        return performSuspendedNetworkCallInternal(serviceType, typeInfo<T>())
    }

    inline fun <reified T : Any> performNetworkCall(serviceType: ServiceType<T>): Flow<Result<T>> {
        return performNetworkCallInternal(serviceType, typeInfo<T>())
    }

    @PublishedApi
    internal suspend fun <T : Any> performSuspendedNetworkCallInternal(
        serviceType: ServiceType<T>,
        typeInfo: TypeInfo,
    ): Result<T> {
        return try {
            val httpResponse = httpClient.request(appConfig.baseUrl) {
                url({
                    pathSegments = serviceType.path.split("/")
                    serviceType.queryParameters.forEach {
                        parameters.append(it.key, it.value)
                    }
                    serviceType.headers.forEach {
                        headers.append(it.key, it.value)
                    }
                })
                method = serviceType.method
            }
            if (!httpResponse.status.isSuccess()) {
                val error: Result<T> = parseNetworkErrorExceptions(httpResponse.status)
                return error
            }
            Result.success(httpResponse.body(typeInfo))
        } catch (ex: Exception) {
            if (ex is CancellationException) throw ex
            Result.failure(ex)
        }
    }

    @PublishedApi
    internal fun <T : Any> performNetworkCallInternal(
        serviceType: ServiceType<T>,
        typeInfo: TypeInfo,
    ): Flow<Result<T>> = flow {
            safeRunSuspend(
                block = {
                    val httpResponse = httpClient.request(appConfig.baseUrl) {
                        url({
                            pathSegments = serviceType.path.split("/")
                            serviceType.queryParameters.forEach {
                                parameters.append(it.key, it.value)
                            }
                            serviceType.headers.forEach {
                                headers.append(it.key, it.value)
                            }
                        })
                        method = serviceType.method
                    }
                    if (!httpResponse.status.isSuccess()) {
                        val error: Result<T> = parseNetworkErrorExceptions(httpResponse.status)
                        emit(error)
                        return@safeRunSuspend
                    }
                    emit(Result.success(httpResponse.body(typeInfo)))
                },
                onNoneCancellationException = {
                    emit(parseAndConvertException(it))
                }
        )
    }.flowOn(dispatcher)

    private fun <T>parseAndConvertException(ex: Throwable): Result<T> = when (ex) {
        is IllegalStateException -> Result.failure(LeboncoinTestException.IllegalStateErrorException("Illegal State: ${ex.message}"))
        is JsonConvertException, is SerializationException -> Result.failure(LeboncoinTestException.JsonParsingErrorException("Json Convert Error: ${ex.message}"))
        is HttpRequestTimeoutException, is ConnectTimeoutException, is SocketTimeoutException -> Result.failure(LeboncoinTestException.TimeoutErrorException("Request Timed Out: ${ex.message}"))
        is UnresolvedAddressException -> Result.failure(LeboncoinTestException.UnknownHostErrorException("Unknown Host: ${ex.message}"))
        is IOException -> Result.failure(LeboncoinTestException.NetworkConnectionException("Network Error: ${ex.message}"))
        else -> Result.failure(LeboncoinTestException.UnknownErrorException("Unknown Error: ${ex.message}"))
    }

    private fun <T>parseNetworkErrorExceptions(httpResponseCode: HttpStatusCode): Result<T> =
        when (httpResponseCode) {
            HttpStatusCode.BadRequest -> Result.failure(
                LeboncoinTestException.BadRequestException("Bad Request")
            )
            HttpStatusCode.Unauthorized -> Result.failure(
                LeboncoinTestException.UnauthorizedException("Unauthorized Request")
            )
            HttpStatusCode.Forbidden -> Result.failure(
                LeboncoinTestException.ForbiddenException("Forbidden Request")
            )
            HttpStatusCode.NotFound -> Result.failure(
                LeboncoinTestException.NotFoundException("Request Not Found")
            )
            HttpStatusCode.InternalServerError -> Result.failure(
                LeboncoinTestException.InternalServerErrorException("Internal Server Error")
            )
            else -> Result.failure(LeboncoinTestException.UnknownErrorException("Unknown Error"))
        }

}

