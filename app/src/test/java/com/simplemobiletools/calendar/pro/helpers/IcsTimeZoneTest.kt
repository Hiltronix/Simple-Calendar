package com.simplemobiletools.calendar.pro.helpers

import org.joda.time.DateTime
import org.joda.time.DateTimeZone
import org.junit.Assert.assertEquals
import org.junit.Test

class IcsTimeZoneTest {

    @Test
    fun NamedZoneOverridesDeviceZone() {

        val parser = Parser()
        val icsValue = ";TZID=Europe/Berlin:20261221T204500"
        val zone = parser.parseIcsTimeZone(icsValue)
        val timestamp = parser.parseDateTimeValue(icsValue.substringAfter(':'), zone)

        assertEquals("Europe/Berlin", zone.id)
        assertEquals(DateTime(2026, 12, 21, 19, 45, DateTimeZone.UTC).millis / 1000L, timestamp)
    }

    @Test
    fun UtcTimestampRemainsUtcWhenZoneIsSpecified() {

        val timestamp = Parser().parseDateTimeValue("20261221T194500Z", DateTimeZone.forID("Europe/Berlin"))

        assertEquals(DateTime(2026, 12, 21, 19, 45, DateTimeZone.UTC).millis / 1000L, timestamp)
    }
}
