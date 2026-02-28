package com.github.marcosnathan.pix

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class CreateStaticQrCodeBody(
    val amount: Float,
    val description: String,
    val projectId: String? = null,
    val externalReference: String? = null,
    val metadata: Map<String, JsonElement>? = null,
)

@Serializable
data class CreateQrCodeBody(
    val amount: Float,
    val description: String,
    val customerId: String? = null,
    val customer: CreatePixCustomerBody? = null,
    val projectId: String? = null,
    val expiresIn: Int? = null,
    val externalReference: String? = null,
    val metadata: Map<String, JsonElement>? = null,
) {
    init {
        require((customer != null && customerId == null) || (customer == null && customerId != null)) {
            "Use Customer OR CustomerId"
        }
    }
}

@Serializable
data class CreatePixCustomerBody(
    val name: String,
    val document: String,
    val email: String? = null,
    val phone: String? = null,
)

@Serializable
enum class PixStatus {
    @SerialName("pending")
    PENDING,
    @SerialName("completed")
    COMPLETED,
    @SerialName("failed")
    FAILED,
    @SerialName("canceled")
    CANCELLED,
}

@Serializable
data class StaticQrCode(
    val id: String,
    val status: PixStatus,
    val amount: Float,
    val currency: String,
    val pixCopyPaste: String,
    val createdAt: String,
    val qrCodeBase64: String,
    val externalReference: String,
)

@Serializable
data class PixCharge(
    val id: String,
    val status: PixStatus,
    val amount: Float,
    val currency: String,
    val pixCopyPaste: String,
    val expiresAt: String,
    val customerId: String,
    val createdAt: String,
    val qrCodeBase64: String,
    val externalReference: String,
)
