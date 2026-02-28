package com.github.marcosnathan.client

import kotlin.test.Test
import kotlin.test.assertFailsWith


class PDevClientTest {

    @Test
    fun `throws illegal argument exception when empty api key`(){
        assertFailsWith<IllegalArgumentException> {
            PDevClient("")
        }
    }
}