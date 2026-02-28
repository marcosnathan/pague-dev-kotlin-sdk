package com.github.marcosnathan.pix

interface Pix {
    suspend fun createStaticQrCode(requestBody: CreateStaticQrCodeBody) : Result<StaticQrCode>

    suspend fun createQrCode(requestBody: CreateQrCodeBody) : Result<PixCharge>
}