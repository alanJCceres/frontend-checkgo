package com.example.checkgo.core.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class ScheduleIntervalDto(
    val startTime: String? = null,
    val endTime: String? = null
)