package com.example.checkgo.feature_user.presentation.screens.attendance

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.checkgo.core.ui.components.CustomButton
import com.example.checkgo.feature_user.presentation.viewmodel.LocationDetailState

@Composable
fun LocationDetailScreen(
    state: LocationDetailState,
    onChange: (LocationDetailState) -> Unit,
    onNext: () -> Unit,
) {
    Box(
        modifier = Modifier
            .systemBarsPadding()
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .padding(20.dp, 50.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "0 DETALLES DE LA UBICACION Y BOTON EMPEZAR REGISTRO")
            Text(text = "ID de la ubicación: ${state.name}")
            CustomButton(
                text = "Empezar registro",
                onClick = onNext,
            )
        }
    }
}