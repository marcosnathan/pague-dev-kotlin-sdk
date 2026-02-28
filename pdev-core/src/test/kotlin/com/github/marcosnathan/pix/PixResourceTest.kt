package com.github.marcosnathan.pix

import com.github.marcosnathan.common.ErrorResponse
import com.github.marcosnathan.exception.PDevException
import com.github.marcosnathan.mockEngine
import com.github.marcosnathan.mockedHttpClient
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import kotlin.test.assertNull


class PixResourceTest {

    @Test
    fun `it should create a static QR Code`() {
        val pixResource = pixResourceMock(
            response = staticQrCodeResponse
        )

        val response = runBlocking { pixResource.createStaticQrCode(createStaticQrCodeBody) }

        response.onSuccess {
            assertEquals(staticQrCodeResponse, it)
        }
        val error = response.exceptionOrNull()
        assertNull(error)
    }

    @Test
    fun `it should create a PIX charge`() {
        val pixResource = pixResourceMock(
            response = pixChargeResponse
        )

        val response = runBlocking { pixResource.createQrCode(createQrCodeBody) }
        val data = response.getOrNull()
        val error = response.exceptionOrNull()
        assertNotNull(data)
        assertNull(error)
        assertEquals(pixChargeResponse, data)
    }

    @Test
    fun `it should throw an error when customer and customer id is used`() {
        assertFailsWith<IllegalArgumentException> {
            CreateQrCodeBody(
                amount = createQrCodeBody.amount,
                description = createQrCodeBody.description,
                customerId = "customer-id-0123456789",
                customer = createQrCodeBody.customer
            )
        }
    }

    @Test
    fun `returns error on invalid data`() {
        val errorResponse = ErrorResponse(
            statusCode = 400,
            error = "BadRequest",
            message = "amount must be a positive integer",
            timestamp = "2025-12-15T22:00:00.000Z",
            details = emptyMap(),
        )

        val pixResource = pixResourceMock(
            response = errorResponse,
            httpStatusCode = HttpStatusCode.BadRequest,
        )

        val response = runBlocking {
            pixResource.createStaticQrCode(
                CreateStaticQrCodeBody(
                    amount = -10F,
                    description = "Pagamento na loja"
                )
            )
        }
        val error = response.exceptionOrNull() as PDevException
        val data = response.getOrNull()
        assertNull(data)
        assertNotNull(error)
        assertEquals(errorResponse, error.errorResponse)
    }

    
    private val createStaticQrCodeBody = CreateStaticQrCodeBody(
        amount = 49.9F,
        description = "Pagamento na loja",
        externalReference = "qr-loja-001",
    )
    
    private val staticQrCodeResponse = StaticQrCode(
        id = "550e8400-e29b-41d4-a716-446655440000",
        status = PixStatus.PENDING,
        amount = 49.9F  ,
        currency = "BRL",
        pixCopyPaste = "00020126580014br.gov.bcb.pix0136...",
        createdAt = "2025-12-15T22:00:00.000Z",
        qrCodeBase64 = "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAA...",
        externalReference = "pedido-12345"
    )

    private val createQrCodeBody = CreateQrCodeBody(
        amount = 150.75F,
        description = "Pagamento do pedido #12345",
        customer = CreatePixCustomerBody(
            name = "João da Silva",
            document = "12345678909",
        ),
        expiresIn = 3600,
        externalReference = "pedido-12345",
    )

    private val pixChargeResponse = PixCharge(
        id = "550e8400-e29b-41d4-a716-446655440000",
        status = PixStatus.PENDING,
        amount = 150.75F,
        currency = "BRL",
        pixCopyPaste = "00020126580014br.gov.bcb.pix0136...",
        expiresAt = "2024-12-31T23:59:59Z",
        customerId = "550e8400-e29b-41d4-a716-446655440001",
        createdAt =  "2025-12-15T22:00:00.000Z",
        qrCodeBase64 = "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAA...",
        externalReference = "pedido-12345"
    )

    private inline fun <reified T> pixResourceMock(
        response: T,
        httpStatusCode: HttpStatusCode = HttpStatusCode.OK,
    ) = PixResource(
        mockedHttpClient(
            mockEngine(
                response = response,
                httpStatusCode = httpStatusCode
            )
        )
    )
}