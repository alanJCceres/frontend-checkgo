package com.example.checkgo.feature_user.data.repository

import com.example.checkgo.core.SessionManager.SessionClearable
import com.example.checkgo.core.data.dto.ErrorResponseDto
import com.example.checkgo.feature_user.data.dto.LocationForUserResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.flow.Flow
import org.mobilenativefoundation.store.store5.Fetcher
import org.mobilenativefoundation.store.store5.Store
import org.mobilenativefoundation.store.store5.StoreBuilder
import org.mobilenativefoundation.store.store5.StoreReadRequest
import org.mobilenativefoundation.store.store5.StoreReadResponse
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ArrivalLocationForUserRepository @Inject constructor(
    private val client: HttpClient
) : SessionClearable {
    private val endpointBase:String = "api/v1/user"
    private val arrivalLocationForUserStore: Store<Any, List<LocationForUserResponseDto>> = StoreBuilder.from(
        fetcher = Fetcher.of {
            val response = client.get("$endpointBase/arrivalLocation")
            if (response.status.value == 200) {
                response.body<List<LocationForUserResponseDto>>()
            } else {
                throw Exception("${response.body<ErrorResponseDto>().message}")
            }
        }
    ).build()

    fun getArrivalLocationsForUser(forceRefresh: Boolean = false): Flow<StoreReadResponse<List<LocationForUserResponseDto>>> {
        val request = if (forceRefresh) {
            StoreReadRequest.fresh(key = Unit)
        } else {
            StoreReadRequest.cached(key = Unit, refresh = false)
        }
        return arrivalLocationForUserStore.stream(request)
    }
    override suspend fun clear() {
        arrivalLocationForUserStore.clear()
    }
}