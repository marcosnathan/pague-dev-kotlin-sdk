package com.github.marcosnathan.client

import io.ktor.client.plugins.logging.LogLevel

data class HttpClientOptions(
    val logLevel: LogLevel = LogLevel.NONE,
    val timeout: Long = 15000L
)
