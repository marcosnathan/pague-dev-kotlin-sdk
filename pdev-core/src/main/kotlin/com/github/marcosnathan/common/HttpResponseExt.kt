package com.github.marcosnathan.common

import com.github.marcosnathan.exception.PDevException
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import io.ktor.http.isSuccess

suspend inline fun <reified T> HttpResponse.parseResponse() : Result<T> =
    if (status.isSuccess()) {
        Result.success(body())
    } else {
        Result.failure(PDevException(body()))
    }