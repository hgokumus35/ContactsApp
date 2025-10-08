package com.hgokumus.contactsapp.utils

import org.json.JSONObject
import retrofit2.Response
import java.nio.channels.UnresolvedAddressException

suspend fun <T> handleApi(
    execute: suspend () -> Response<T>
): Result<T, NetworkError> {
    return try {
        val response = execute()
        val body = response.body()
        val errorMessage = response.errorBody()?.charStream()?.readText()?.let { JSONObject(it) }?.getString("message")

        when (response.code()) {
            in 200..299 -> {
                if (body == null) Result.Error(NetworkError.SUCCESS_OTHER_THAN_200)
                else Result.Success(body)
            }

            400 -> {
                NetworkError.BAD_REQUEST.message = errorMessage
                Result.Error(NetworkError.BAD_REQUEST)
            }
            401 -> {
                NetworkError.UNAUTHORIZED.message = errorMessage
                Result.Error(NetworkError.UNAUTHORIZED)
            }
            404 -> {
                NetworkError.NOT_FOUND.message = errorMessage
                Result.Error(NetworkError.NOT_FOUND)
            }
            406 -> {
                NetworkError.NOT_ACCEPTABLE.message = errorMessage
                Result.Error(NetworkError.NOT_ACCEPTABLE)
            }
            409 -> {
                NetworkError.CONFLICT.message = errorMessage
                Result.Error(NetworkError.CONFLICT)
            }
            408 -> {
                NetworkError.REQUEST_TIMEOUT.message = errorMessage
                Result.Error(NetworkError.REQUEST_TIMEOUT)
            }
            413 -> {
                NetworkError.PAYLOAD_TOO_LARGE.message = errorMessage
                Result.Error(NetworkError.PAYLOAD_TOO_LARGE)
            }
            422 -> {
                NetworkError.UNPROCESSABLE_ENTITY.message = errorMessage
                Result.Error(NetworkError.UNPROCESSABLE_ENTITY)
            }
            in 500..599 -> {
                NetworkError.SERVER_ERROR.message = errorMessage
                Result.Error(NetworkError.SERVER_ERROR)
            }
            else -> {
                NetworkError.UNKNOWN.message = errorMessage
                Result.Error(NetworkError.UNKNOWN)
            }
        }
    } catch (e: UnresolvedAddressException) {
        NetworkError.NO_INTERNET.message = "Lütfen internet bağlantınızı kontrol edin."
        return Result.Error(NetworkError.NO_INTERNET)
    } catch (e: Throwable) {
        Result.Error(NetworkError.UNKNOWN)
    }
}