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
import com.example.checkgo.feature_user.presentation.viewmodel.AttendaceReviewState
import com.example.checkgo.feature_user.presentation.viewmodel.SaveAttendanceState

@Composable
fun AttendanceReviewScreen(
    state: AttendaceReviewState,
    saveState: SaveAttendanceState,
    onChange: (AttendaceReviewState) -> Unit,
    onSave: () -> Unit,
) {
    val isSaving = saveState is SaveAttendanceState.Saving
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
            Text(text = "4 resumen del registro, boton: registrar asistencia. boton: tomar otra foto.")
            CustomButton(
                text = "Registrar asistencia",
                onClick = onSave,
                loadingText = "Registrando...",
                isLoading = isSaving,
                enabled = !isSaving,
            )
        }
    }
}