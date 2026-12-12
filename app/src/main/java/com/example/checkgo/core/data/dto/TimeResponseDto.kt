package com.example.checkgo.core.data.dto

import kotlinx.serialization.Serializable

@Serializable
class TimeResponseDto (
    val timeUtc: String,
    val epochMillis: Long
)