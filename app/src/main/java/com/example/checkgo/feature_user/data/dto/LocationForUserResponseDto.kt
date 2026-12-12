package com.example.checkgo.feature_user.data.dto

import com.example.checkgo.core.data.dto.LocationScheduleDto
import kotlinx.serialization.Serializable

@Serializable
data class LocationForUserResponseDto (
    val publicId: String,
    val locationName: String,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val arrivalOnly: Boolean,
    val exitOnly: Boolean,
    val arrivalAndDeparture: Boolean,
    val tolerance: Int,
    val radio: Int,
    val createdBy: String,
    val locationSchedules: List<LocationScheduleDto>
)