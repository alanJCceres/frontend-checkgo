package com.example.checkgo.feature_user.presentation.screens.attendance

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.checkgo.core.ui.components.CustomTopToast
import com.example.checkgo.feature_user.presentation.viewmodel.AttendanceViewModel
import com.example.checkgo.feature_user.presentation.viewmodel.RegisterAttendanceUiEvent
import kotlinx.coroutines.delay
import kotlinx.serialization.Serializable

@Serializable data class AttendanceGraph(val locationId: String)
@Serializable object LocationDetailScreen
@Serializable object AttendanceMapScreen
@Serializable object TakePhotoScreen
@Serializable object AttendanceReviewScreen


fun NavGraphBuilder.attendanceGraph(navController: NavHostController){
    navigation<AttendanceGraph>(startDestination = LocationDetailScreen){

        composable<LocationDetailScreen> { entry ->
            val parent = remember<Any> (entry) { navController.getBackStackEntry<AttendanceGraph>() }
            val vm: AttendanceViewModel = hiltViewModel(parent as ViewModelStoreOwner)
            val state by vm.uiState.collectAsStateWithLifecycle()

            LocationDetailScreen(
                state = state.locationDetailState,
                onChange = { },
                onNext = { navController.navigate(AttendanceMapScreen) },
            )
        }

        composable<AttendanceMapScreen> { entry ->
            val parent = remember<Any> (entry) { navController.getBackStackEntry<AttendanceGraph>() }
            val vm: AttendanceViewModel = hiltViewModel(parent as ViewModelStoreOwner)
            val state by vm.uiState.collectAsStateWithLifecycle()

            AttendanceMapScreen(
                state = state.attendanceMapState,
                onChange = { },
                onNext = { navController.navigate(TakePhotoScreen) },
            )
        }

        composable<TakePhotoScreen> { entry ->
            val parent = remember<Any> (entry) { navController.getBackStackEntry<AttendanceGraph>() }
            val vm: AttendanceViewModel = hiltViewModel(parent as ViewModelStoreOwner)
            val state by vm.uiState.collectAsStateWithLifecycle()

            TakePhotoScreen(
                state = state.takePhotoState,
                onChange = { },
                onNext = { navController.navigate(AttendanceReviewScreen) },
            )
        }

        composable<AttendanceReviewScreen> { entry ->
            val parent = remember<Any> (entry) { navController.getBackStackEntry<AttendanceGraph>() }
            val vm: AttendanceViewModel = hiltViewModel(parent as ViewModelStoreOwner)
            val state by vm.uiState.collectAsStateWithLifecycle()
            val saveState by vm.saveState.collectAsStateWithLifecycle()

            var toastMessage by remember { mutableStateOf<String?>(null) }
            var isErrorToast by remember { mutableStateOf(true) }

            LaunchedEffect(toastMessage) {
                if (toastMessage != null) {
                    delay(4000)
                    toastMessage = null
                }
            }
            LaunchedEffect(Unit) {
                vm.navigationEvent.collect { event ->
                    when (event) {
                        is RegisterAttendanceUiEvent.Navigate -> {
                            navController.navigate(event.route) {
                                popUpTo<AttendanceGraph> { inclusive = true }
                            }
                        }
                        is RegisterAttendanceUiEvent.ShowToast -> {
                            isErrorToast = event.isError
                            toastMessage = event.message
                        }
                    }
                }
            }
            Box(modifier = Modifier.fillMaxSize()) {
                AttendanceReviewScreen(
                    state = state.attendaceReviewState,
                    saveState = saveState,
                    onChange = { },
                    onSave = vm::saveAttendance,
                )
                AnimatedVisibility(
                    visible = toastMessage != null,
                    enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
                    exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut(),
                    modifier = Modifier.align(Alignment.TopCenter)
                ) {
                    toastMessage?.let { message ->
                        CustomTopToast(message = message, isError = isErrorToast)
                    }
                }
            }
        }

        composable<AttendanceSuccessRoute> {
            AttendanceSuccessScreen(
                onFinish = { navController.navigate("homeUser") }
            )
        }
    }
}