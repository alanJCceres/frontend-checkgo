package com.example.checkgo.core.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class LocationScheduleDto(
    val day: String,
    val enabled: Boolean,
    val intervalos: List<ScheduleIntervalDto>
)