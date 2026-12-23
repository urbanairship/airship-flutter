package com.airship.flutter

import io.flutter.plugin.common.MethodCall
import org.junit.Assert.assertEquals
import org.junit.Test

class ExtensionsTest {

    @Test
    fun longArgAcceptsInt() {
        assertEquals(1000L, MethodCall("method", 1000).longArg())
    }

    @Test
    fun longArgAcceptsLong() {
        assertEquals(5_000_000_000L, MethodCall("method", 5_000_000_000L).longArg())
    }
}
