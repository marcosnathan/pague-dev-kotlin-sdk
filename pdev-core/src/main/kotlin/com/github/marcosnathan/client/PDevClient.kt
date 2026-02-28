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
    /**
     * Pague.dev API Key
     */
    apiKey: String,

    /**
     * The HTTP engine used for making network requests
     */
    engine: HttpClientEngine = CIO.create(),

    /**
     * Http client configuration options for the client
     */
    httpClientOptions: HttpClientOptions = HttpClientOptions(),
) {
    init {
        require(apiKey.isNotBlank()) { "API key must not be blank" }
    }

    /**
     * Initialize the Http client
     */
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

    /**
     * Handle Pix operations within The Pague.dev API
     */
    val pix = PixResource(httpClient)
}