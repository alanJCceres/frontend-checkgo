package com.example.checkgo.core.common

import java.time.Clock
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeParseException
import javax.inject.Inject

class GreetingFormatter @Inject constructor() {
    private val clock: Clock = Clock.systemDefaultZone()
    fun getGreeting(
        fechaIso: String,
        zonaHoraria: ZoneId = clock.zone
    ): String {
        val instant = try {
            Instant.parse(fechaIso)
        } catch (_: DateTimeParseException) {
            return ""
        }

        val horaLocal = instant.atZone(zonaHoraria).hour

        return when (horaLocal) {
            in 5..11 -> "Buenos días"
            in 12..18 -> "Buenas tardes"
            else -> "Buenas noches"
        }
    }
}