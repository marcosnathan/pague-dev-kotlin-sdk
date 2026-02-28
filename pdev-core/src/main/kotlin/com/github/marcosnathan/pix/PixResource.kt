package com.github.marcosnathan.pix

import com.github.marcosnathan.common.parseResponse
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class PixResource(
    private val httpClient: HttpClient
) : Pix {

    override suspend fun createStaticQrCode(requestBody: CreateStaticQrCodeBody): Result<StaticQrCode> {
        return httpClient.post("/pix/qrcode-static"){
            setBody(requestBody)
        }.parseResponse()
    }

    override suspend fun createQrCode(requestBody: CreateQrCodeBody): Result<PixCharge> {
        return httpClient.post("/pix") {
            setBody(requestBody)
        }.parseResponse()
    }
}