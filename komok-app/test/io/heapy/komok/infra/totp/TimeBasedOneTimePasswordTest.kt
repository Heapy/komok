package io.heapy.komok.infra.totp

import io.heapy.komok.UnitTest
import io.heapy.komok.tech.time.TimeSource
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset

class TimeBasedOneTimePasswordTest {
    private fun serviceAt(epochSecond: Long) = createTimeBasedOneTimePasswordModule {
        timeSourceModule {
            timeSource {
                TimeSource(Clock.fixed(Instant.ofEpochSecond(epochSecond), ZoneOffset.UTC))
            }
        }
    }.timeBasedOneTimePasswordService

    @UnitTest
    fun generate() {
        assertEquals("476288", serviceAt(1720159128).generate("JBSWY3DPEHPK3PXP"))
    }

    @UnitTest
    fun validate() {
        val secret = "JBSWY3DPEHPK3PXP"
        assertTrue(serviceAt(1720159128).validate(secret, "476288"))
        assertFalse(serviceAt(1720159158).validate(secret, "476288"))
    }
}
