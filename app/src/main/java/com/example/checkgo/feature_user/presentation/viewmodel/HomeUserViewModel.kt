package com.example.checkgo.feature_user.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.checkgo.core.SessionManager.SessionManager
import com.example.checkgo.core.common.DeviceInfoProvider
import com.example.checkgo.core.common.GreetingFormatter
import com.example.checkgo.core.data.dto.DeviceRequestDto
import com.example.checkgo.core.data.dto.TimeResponseDto
import com.example.checkgo.core.data.localStorage.AppDataStoreManager
import com.example.checkgo.core.data.localStorage.TokenManager
import com.example.checkgo.core.domain.usecase.GetServerTimeUseCase
import com.example.checkgo.feature_admin.presentation.viewmodel.UserUiState
import com.example.checkgo.feature_auth.presentation.viewmodel.RegisterUiEvent
import com.example.checkgo.feature_user.data.dto.LocationForUserResponseDto
import com.example.checkgo.feature_user.domain.usecase.ArrivalLocationForUserUseCase
import com.example.checkgo.feature_user.domain.usecase.RegisterDeviceUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.mobilenativefoundation.store.store5.StoreReadResponse
import javax.inject.Inject
sealed interface SectionState<out T> {
    data object Loading : SectionState<Nothing>
    data class Success<T>(val data: T) : SectionState<T>
    data class Error(val message: String) : SectionState<Nothing>
}
sealed class HomeUiEvent{
    data class ShowErrorToast(val message: String): HomeUiEvent()
}
data class HomeUserUiState(
    val greeting : String = "",
    val serverTime: SectionState<TimeResponseDto> = SectionState.Loading,
    //val ultimoRegistro: SectionState<> = SectionState.Loading,
    val arrivalLocations: SectionState<List<LocationForUserResponseDto>> = SectionState.Loading,
    val isRefreshing: Boolean = false,
)
@HiltViewModel
class HomeUserViewModel @Inject constructor(
    private val appDataStoreManager: AppDataStoreManager,
    private val registerDeviceUseCase: RegisterDeviceUseCase,
    private val getServerTimeUseCase: GetServerTimeUseCase,
    private val arrivalLocationForUserUseCase: ArrivalLocationForUserUseCase,
    private val deviceInfoProvider: DeviceInfoProvider,
    private val greetingFormatter: GreetingFormatter = GreetingFormatter()

): ViewModel(){
    private val _uiState = MutableStateFlow(HomeUserUiState())
    val uiState: StateFlow<HomeUserUiState> = _uiState.asStateFlow()
    private val _showSecuritySheet = MutableStateFlow(false)
    val showSecuritySheet: StateFlow<Boolean> = _showSecuritySheet.asStateFlow()
    private val _navigationEvent = Channel<HomeUiEvent>()
    val navigationEvent = _navigationEvent.receiveAsFlow()
    private var locationsJob: Job? = null

    init {
        checkAndRegisterDeviceAutomatically()
        loadArrivalLocations()
    }

    private fun checkAndRegisterDeviceAutomatically() {
        viewModelScope.launch {

            val needsRegistration = appDataStoreManager.getNeedsRegistration()
            if (needsRegistration) {
                val getAndroidId = deviceInfoProvider.getAndroidId()
                val deviceRequest = DeviceRequestDto(
                    androidId=getAndroidId
                )
                registerDeviceUseCase(deviceRequest).fold(
                    onSuccess = {
                        appDataStoreManager.saveNeedsRegistration(false)
                        _showSecuritySheet.value = true
                    },
                    onFailure = { exception ->
                        val errorMessage = exception.message?:"Error desconocido"
                        _navigationEvent.send(HomeUiEvent.ShowErrorToast(errorMessage))
                    }
                )
            }
        }
    }

    fun loadArrivalLocations(forceRefresh: Boolean = false) {
        locationsJob?.cancel()
        locationsJob = viewModelScope.launch {
            arrivalLocationForUserUseCase(forceRefresh).collect { response ->
                _uiState.update {
                    it.copy(arrivalLocations = response.toListSection(it.arrivalLocations))
                }
            }
        }
    }
    fun getMainData(){
        viewModelScope.launch {
            launch {
                val result = getServerTimeUseCase()
                _uiState.update { it.copy(serverTime = result.toSection()) }

                when (val time = _uiState.value.serverTime) {
                    is SectionState.Loading -> _uiState.update { it.copy(greeting = "Cargando...") }
                    is SectionState.Success ->
                        _uiState.update { it.copy(greeting = greetingFormatter.getGreeting(time.data.timeUtc)) }
                    is SectionState.Error -> _uiState.update { it.copy(greeting = "") }
                }
            }
        }
    }
    fun dismissSecuritySheet() {
        _showSecuritySheet.value = false
    }

    private fun <T> Result<T>.toSection(): SectionState<T> = fold(
        onSuccess = { SectionState.Success(it) },
        onFailure = { SectionState.Error(it.toUserMessage()) }
    )

    private fun Throwable.toUserMessage(): String = when (this) {
        is java.net.UnknownHostException -> "Sin conexión a internet."
        is java.net.SocketTimeoutException -> "El servidor tardó demasiado en responder."
        else -> "Ocurrió un error inesperado, salga de la app y vuelva a ingresar."
    }

    private fun <T> StoreReadResponse<List<T>>.toListSection(
        current: SectionState<List<T>>
    ): SectionState<List<T>> = when (this) {
        is StoreReadResponse.Loading ->
            if (current is SectionState.Success) current else SectionState.Loading

        is StoreReadResponse.Data -> SectionState.Success(value)

        is StoreReadResponse.NoNewData -> current

        is StoreReadResponse.Error.Exception ->
            if (current is SectionState.Success) current
            else SectionState.Error(error.toUserMessage())

        is StoreReadResponse.Error.Message ->
            if (current is SectionState.Success) current
            else SectionState.Error(message)

        else -> current
    }
}