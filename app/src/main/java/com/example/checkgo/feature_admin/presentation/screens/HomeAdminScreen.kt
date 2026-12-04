package com.example.checkgo.feature_admin.presentation.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.checkgo.core.ui.components.CustomButton
import com.example.checkgo.core.ui.components.GlassDateTimeCard
import com.example.checkgo.core.ui.components.HeaderGradientBackground
import com.example.checkgo.core.ui.theme.StyleTextBody
import com.example.checkgo.core.ui.theme.StyleTextTituloHeader
import com.example.checkgo.feature_admin.presentation.screens.registerLocationScreen.RegisterLocationGraph
import com.example.checkgo.feature_admin.presentation.viewmodel.HomeAdminViewModel
import java.time.Instant

@Composable
fun HomeAdminScreen(
navController: NavController,
viewModel: HomeAdminViewModel = hiltViewModel()
) {
    HeaderGradientBackground(){
        Box(
            modifier = Modifier
                .systemBarsPadding()
                .padding(20.dp, 50.dp)
                .fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(

                    ) {
                        Text(
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFFbfdbfe),
                            text = "Buenas noches",

                        )
                        Text(
                            style = StyleTextTituloHeader,
                            color = Color.White,
                            fontSize = 36.sp,
                            text = "Hola, Alan")
                    }
                    Column() {
                        Text(
                            color = Color(0xFFbfdbfe),
                            style = StyleTextBody,
                            text = "Hoy")
                        Text(
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            style = StyleTextBody,
                            text = "0 registros")
                    }
                }
                GlassDateTimeCard(
                    dateTime = Instant.parse("2026-12-02T15:30:00Z"),
                    modifier = Modifier.fillMaxWidth()
                )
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
//            Column(
//                modifier = Modifier
//                    .fillMaxSize(),
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                Text(text = "HOME ADMIN")
//                CustomButton(
//                    isPrimary = false,
//                    text="Agregar usuario",
//                    onClick = {navController.navigate("registerUser")}
//                )
//                Spacer(modifier = Modifier.height(16.dp))
//                CustomButton(
//                    isPrimary = false,
//                    text="Agregar ubicación",
//                    onClick = {navController.navigate(RegisterLocationGraph)}
//                )
//                Spacer(modifier = Modifier.height(16.dp))
//                CustomButton(
//                    text="cerrar sesion",
//                    onClick = {
//                        viewModel.logout {
//                            navController.navigate("login") {
//                                popUpTo(navController.graph.id) {
//                                    inclusive = true
//                                }
//                            }
//                        }
//                    }
//                )
//            }
        }
    }

}