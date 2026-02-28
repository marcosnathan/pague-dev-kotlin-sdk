package com.github.marcosnathan.exception

import com.github.marcosnathan.common.ErrorResponse

class PDevException(
    errorResponse: ErrorResponse
) : RuntimeException(errorResponse.message)