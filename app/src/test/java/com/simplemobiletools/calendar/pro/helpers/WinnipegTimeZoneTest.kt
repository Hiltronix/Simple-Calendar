package com.simplemobiletools.calendar.pro.helpers

import org.joda.time.DateTime
import org.joda.time.DateTimeZone
import org.junit.Assert.assertEquals
import org.junit.Test

class WinnipegTimeZoneTest {

    @Test
    fun WinnipegDecember2026UsesUtcMinusFive() {

        val winnipeg = DateTimeZone.forID("America/Winnipeg")
        val appointmentUtc = DateTime(2026, 12, 21, 19, 45, DateTimeZone.UTC)
        val appointmentLocal = appointmentUtc.withZone(winnipeg)

        assertEquals(-5 * 60 * 60 * 1000, winnipeg.getOffset(appointmentUtc.millis))
        assertEquals(14, appointmentLocal.hourOfDay)
        assertEquals(45, appointmentLocal.minuteOfHour)
    }


    @Test
    fun WinnipegJanuary2026RetainsHistoricalUtcMinusSix() {

        val winnipeg = DateTimeZone.forID("America/Winnipeg")
        val beforeChangeUtc = DateTime(2026, 1, 15, 18, 0, DateTimeZone.UTC)

        assertEquals(-6 * 60 * 60 * 1000, winnipeg.getOffset(beforeChangeUtc.millis))
    }
}
