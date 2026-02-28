package com.github.marcosnathan.common

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class ErrorResponse(
    val statusCode: Int,
    val error: String,
    val message: String,
    val timestamp: String,
    val details: Map<String, JsonElement>? = null,
    val traceId: String? = null,
)
