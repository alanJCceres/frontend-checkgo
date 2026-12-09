package com.example.checkgo.feature_admin.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.checkgo.core.ui.components.CustomButton
import com.example.checkgo.feature_admin.presentation.viewmodel.SettingsAdminViewModel

@Composable
fun SettingsAdminScreen(
    navController: NavController,
    viewModel: SettingsAdminViewModel = hiltViewModel()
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
            CustomButton(
            text="cerrar sesion",
            onClick = {
                viewModel.logout {
                    navController.navigate("login") {
                        popUpTo(navController.graph.id) {
                            inclusive = true
                        }
                    }
                }
            }
            )
        }
    }
}