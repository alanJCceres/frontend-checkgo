package com.example.checkgo.feature_user.domain.usecase

import com.example.checkgo.feature_user.data.dto.LocationForUserResponseDto
import com.example.checkgo.feature_user.data.repository.ArrivalLocationForUserRepository
import kotlinx.coroutines.flow.Flow
import org.mobilenativefoundation.store.store5.StoreReadResponse
import javax.inject.Inject

class ArrivalLocationForUserUseCase @Inject constructor(
    private val repository: ArrivalLocationForUserRepository
) {
    operator fun invoke(forceRefresh: Boolean = false): Flow<StoreReadResponse<List<LocationForUserResponseDto>>> {
        return repository.getArrivalLocationsForUser(forceRefresh)
    }
}