package com.github.marcosnathan.client

import com.github.marcosnathan.Constants
import com.github.marcosnathan.pix.PixResource
import io.ktor.client.*
import io.ktor.client.engine.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.serialization.kotlinx.json.*

class PDevClient(
    apiKey: String,
    engine: HttpClientEngine = CIO.create(),
    httpClientOptions: HttpClientOptions = HttpClientOptions(),
) {
    init {
        require(apiKey.isNotBlank()) { "API key must not be blank" }
    }

    private val httpClient = HttpClient(engine) {
        install(ContentNegotiation) {
            json()
        }
        install(Logging) {
            level = httpClientOptions.logLevel
        }
        install(HttpTimeout) {
            requestTimeoutMillis = httpClientOptions.timeout
        }
        defaultRequest {
            url(Constants.BASE_URL)
            headers {
                "X-API-Key" to apiKey
                "Content-Type" to "application/json"
                "User-Agent" to Constants.USER_AGENT
            }
        }
    }

    val pix = PixResource(httpClient)
}