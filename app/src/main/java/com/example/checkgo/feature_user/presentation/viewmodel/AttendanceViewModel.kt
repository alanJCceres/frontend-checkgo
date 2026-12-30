package com.example.checkgo.feature_user.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.checkgo.feature_user.presentation.screens.attendance.AttendanceGraph
import com.example.checkgo.feature_user.presentation.screens.attendance.AttendanceSuccessRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LocationDetailState(
    val name: String=""
)
data class AttendanceMapState(
    val name: String = "",
)
data class TakePhotoState(
    val name: String=""
)
data class AttendaceReviewState(
    val name: String = "",
)

sealed interface RegisterAttendanceUiEvent{
    data class Navigate(val route: Any) : RegisterAttendanceUiEvent
    data class ShowToast(val message: String, val isError: Boolean = true) : RegisterAttendanceUiEvent
}
sealed interface SaveAttendanceState {
    data object Idle : SaveAttendanceState
    data object Saving : SaveAttendanceState
    data object Success : SaveAttendanceState
    data class Error(val message: String) : SaveAttendanceState
}

data class AttendanceUiState(
    val attendanceMapState: AttendanceMapState = AttendanceMapState(),
    val attendaceReviewState: AttendaceReviewState = AttendaceReviewState(),
    val locationDetailState: LocationDetailState = LocationDetailState(),
    val takePhotoState: TakePhotoState = TakePhotoState()
)

@HiltViewModel
class AttendanceViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {
    private val _uiState = MutableStateFlow(AttendanceUiState())
    val uiState = _uiState.asStateFlow()
    private val _navigationEvent = Channel<RegisterAttendanceUiEvent>(Channel.BUFFERED)
    val navigationEvent = _navigationEvent.receiveAsFlow()

    private val _saveState = MutableStateFlow<SaveAttendanceState>(SaveAttendanceState.Idle)
    val saveState = _saveState.asStateFlow()

    private val locationId = savedStateHandle.toRoute<AttendanceGraph>().locationId
    init {
//        viewModelScope.launch {
//            val location = getArrivalLocation(locationId)
//        }
        _uiState.value = _uiState.value.copy(
            locationDetailState = _uiState.value.locationDetailState.copy(
                name = locationId
            )
        )
    }

    fun saveAttendance() {

        if (_saveState.value is SaveAttendanceState.Saving) return
        _saveState.value = SaveAttendanceState.Saving
        viewModelScope.launch {

            delay(1500)

            //Result.failure<String>(Exception("Error simulado")).fold(
            Result.success("Ubicación registrada").fold(
                onSuccess = { message ->
                    _saveState.value = SaveAttendanceState.Success
                    _navigationEvent.send(RegisterAttendanceUiEvent.Navigate(AttendanceSuccessRoute))
                    _saveState.value = SaveAttendanceState.Idle
                },
                onFailure = { exception ->
                    _saveState.value = SaveAttendanceState.Idle
                    _navigationEvent.send(
                        RegisterAttendanceUiEvent.ShowToast(exception.message ?: "Error desconocido")
                    )
                }
            )
        }

    }
}