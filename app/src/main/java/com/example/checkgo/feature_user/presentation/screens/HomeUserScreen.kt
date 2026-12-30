package com.example.checkgo.feature_user.presentation.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.checkgo.feature_user.presentation.viewmodel.HomeUserViewModel
import androidx.compose.runtime.*
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.checkgo.core.common.LocalBottomBarPadding
import com.example.checkgo.core.ui.components.CardArrivalLocation
import com.example.checkgo.core.ui.components.CustomTopToast
import com.example.checkgo.core.ui.components.GlassDateTimeCard
import com.example.checkgo.core.ui.components.HeaderGradientBackground
import com.example.checkgo.core.ui.theme.LightColorSecondary
import com.example.checkgo.core.ui.theme.LightColorTertiary
import com.example.checkgo.core.ui.theme.LightTextColorSecundario
import com.example.checkgo.core.ui.theme.StyleTextSubHeader
import com.example.checkgo.core.ui.theme.StyleTextTituloBody
import com.example.checkgo.core.ui.theme.StyleTextTituloHeader
import com.example.checkgo.core.ui.components.CardRecordUser
import com.example.checkgo.core.ui.components.EmptyStateView
import com.example.checkgo.feature_user.presentation.components.SecurityBottomSheet
import com.example.checkgo.feature_user.presentation.screens.attendance.AttendanceGraph
import com.example.checkgo.feature_user.presentation.viewmodel.HomeUiEvent
import com.example.checkgo.feature_user.presentation.viewmodel.SectionState
import kotlinx.coroutines.delay
import java.time.Instant

@Composable
fun HomeUserScreen(
    navController: NavController,
    viewModel: HomeUserViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val showSecuritySheet by viewModel.showSecuritySheet.collectAsState()
    var toastMessage by remember { mutableStateOf<String?>(null) }
    var isErrorToast by remember {mutableStateOf(true)}


    LifecycleEventEffect(Lifecycle.Event.ON_START) {
        viewModel.getMainData()
    }

    LaunchedEffect(toastMessage) {
        if (toastMessage!=null){
            delay(4000)
            toastMessage=null
        }
    }
    LaunchedEffect(Unit) {
        viewModel.navigationEvent.collect{ event ->
            when(event){
                is HomeUiEvent.ShowErrorToast ->{
                    isErrorToast=true
                    toastMessage=event.message
                }
            }
        }
    }
    HeaderGradientBackground(){
        Box(
            modifier = Modifier
                .systemBarsPadding()
                .padding(20.dp,40.dp,20.dp,0.dp)
                .fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(26.dp)
            ) {
                //CABECERA
                Column(
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Column(horizontalAlignment = Alignment.Start,) {
                        Text(
                            fontWeight = FontWeight.SemiBold,
                            color = LightColorTertiary,
                            text = state.greeting,

                            )
                        Text(
                            style = StyleTextTituloHeader,
                            color = Color.White,
                            fontSize = 36.sp,
                            text = "Hola, ...")
                    }
                    when(state.serverTime){
                        is SectionState.Loading -> CircularProgressIndicator(  modifier = Modifier.size(16.dp))
                        is SectionState.Success ->
                            GlassDateTimeCard(
                                dateTime = Instant.parse((state.serverTime as SectionState.Success).data.timeUtc),
                                modifier = Modifier.fillMaxWidth()
                            )
                        is SectionState.Error ->
                            Column(
                                modifier = Modifier.align(Alignment.CenterHorizontally),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(text = (state.serverTime as SectionState.Error).message, color = Color.White)
                            }

                    }
                }
                Column(
                    modifier = Modifier
                        .shadow(
                            elevation = 8.dp,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .background(
                            color = Color.White,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(15.dp),

                ){
                    Text(text = "Último registro", style=StyleTextTituloBody, color = Color.Gray)
                    CardRecordUser(onOpenInfo = {},isEntrada = false, otherDevice = true,isForUser = true)
                }
                //ULTIMOS REGISTROS
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(bottom = LocalBottomBarPadding.current + 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Text(text = "Mis ubicaciones",
                            style= StyleTextTituloBody,
                            color = LightColorSecondary
                        )
                        Text(text = "Selecciona una ubicación para registrar tu asistencia",
                            style= StyleTextSubHeader,
                            color = LightTextColorSecundario
                        )
                    }
                    when (state.arrivalLocations) {
                        is SectionState.Loading -> {
                            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                        }

                        is SectionState.Error -> {
                            Column(
                                modifier = Modifier.align(Alignment.CenterHorizontally),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text((state.arrivalLocations as SectionState.Error).message, color = Color(0xFFE65100))
                                OutlinedButton(onClick = {viewModel.loadArrivalLocations(true)}) { Text("Reintentar") }
                            }
                        }

                        is SectionState.Success -> {
                            if ((state.arrivalLocations as SectionState.Success).data.isEmpty()) {
                                EmptyStateView(
                                    title = "Sin ubicaciones",
                                    description = "Actualmente no tiene ubicaciones asignadas."
                                )
                            } else {
                                (state.arrivalLocations as SectionState.Success).data.forEach { location ->
                                    key(location.publicId) {
                                        CardArrivalLocation(
                                            locationName = location.locationName,
                                            locationAddress = location.address,
                                            arrivalOnly = location.arrivalOnly,
                                            exitOnly = location.exitOnly,
                                            arrivalAndDeparture = location.arrivalAndDeparture,
                                            onOpenInfo = {navController.navigate(AttendanceGraph(location.publicId))}
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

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

        if (showSecuritySheet) {
            SecurityBottomSheet(
                onDismissRequest = {
                    viewModel.dismissSecuritySheet()
                }
            )
        }
    }
}