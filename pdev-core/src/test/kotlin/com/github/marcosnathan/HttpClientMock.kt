package com.github.marcosnathan

import io.ktor.client.*
import io.ktor.client.engine.mock.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

inline fun <reified T> mockEngine(
    response: T,
    httpStatusCode: HttpStatusCode,
) = MockEngine { _ ->
    respond(
        content = Json.encodeToString(response),
        status = httpStatusCode,
        headers = headersOf(HttpHeaders.ContentType, ContentType.Application.Json.toString())
    )
}

fun mockedHttpClient(mockEngine: MockEngine) = HttpClient(mockEngine) {
    install(ContentNegotiation) {
        json()
    }
    defaultRequest {
        url(Constants.BASE_URL)
        headers {
            append("X-API-Key", "test-api-key")
            append("Content-Type" , "application/json")
            append("User-Agent" , Constants.USER_AGENT)
        }
    }
}