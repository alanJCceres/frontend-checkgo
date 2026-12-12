package com.example.checkgo.core.data.repository

import com.example.checkgo.core.data.dto.DeviceRequestDto
import com.example.checkgo.core.data.dto.TimeResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SharedRepository @Inject constructor(
    private val client: HttpClient
) {
    private val endpointBase:String = "api/v1/shared"
    suspend fun putAndroidId(request: DeviceRequestDto):HttpResponse{
        return client.put("${endpointBase}/device") {
            setBody(request)
        }
    }
    suspend fun getTimeUtc(): HttpResponse {
        return client.get("$endpointBase/time")
    }
}