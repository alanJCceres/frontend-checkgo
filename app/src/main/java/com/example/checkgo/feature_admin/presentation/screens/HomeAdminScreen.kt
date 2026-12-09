package com.example.checkgo.feature_admin.presentation.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import com.example.checkgo.core.common.LocalBottomBarPadding
import com.example.checkgo.core.ui.components.CustomButton
import com.example.checkgo.core.ui.components.GlassDateTimeCard
import com.example.checkgo.core.ui.components.HeaderGradientBackground
import com.example.checkgo.core.ui.components.QuickAccessButton
import com.example.checkgo.core.ui.theme.LightColorPrimary
import com.example.checkgo.core.ui.theme.LightColorSecondary
import com.example.checkgo.core.ui.theme.LightColorTertiary
import com.example.checkgo.core.ui.theme.LightTextColorSecundario
import com.example.checkgo.core.ui.theme.StyleTextBody
import com.example.checkgo.core.ui.theme.StyleTextSubHeader
import com.example.checkgo.core.ui.theme.StyleTextTituloBody
import com.example.checkgo.core.ui.theme.StyleTextTituloHeader
import com.example.checkgo.feature_admin.presentation.components.CardRecordUser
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
                .padding(20.dp,40.dp,20.dp,0.dp)
                .fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(26.dp)
            ) {
                //CABECERA
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column() {
                            Text(
                                fontWeight = FontWeight.SemiBold,
                                color = LightColorTertiary,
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
                                color = LightColorTertiary,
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
                }
                //BOTONES DE ACCESO RAPIDO
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    QuickAccessButton(
                        icon = Icons.Default.Person,
                        iconColor = LightColorPrimary,
                        titleColor = LightColorSecondary,
                        descriptionColor = LightTextColorSecundario,
                        title = "Crear usuario",
                        description = "Agrega personal y asigna control",
                        color = Color.White,
                        onClick = {navController.navigate("registerUser")},
                        modifier = Modifier.weight(1f)
                    )
                    QuickAccessButton(
                        icon = Icons.Default.MyLocation,
                        iconColor = Color.White,
                        titleColor = Color.White,
                        descriptionColor = LightColorTertiary,
                        title = "Crear punto",
                        description = "Nuevo punto de llegada",
                        color = LightColorSecondary,
                        onClick = {navController.navigate(RegisterLocationGraph)},
                        modifier = Modifier.weight(1f)
                    )
                }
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
                        Text(text = "Ultimos registros",
                            style= StyleTextTituloBody,
                            color = LightColorSecondary
                        )
                        Text(text = "Actividad reciente de tu equipo",
                            style= StyleTextSubHeader,
                            color = LightTextColorSecundario
                        )
                    }
                    repeat(3) {
                        CardRecordUser {}
                    }
//                    LazyColumn(
//                        modifier = Modifier
//                            .fillMaxSize()
//                            .weight(1f),
//                        contentPadding = PaddingValues(
//                            bottom = LocalBottomBarPadding.current + 16.dp
//                        )
//                        //contentPadding = PaddingValues(top = 16.dp)
//                    ){
//                        items(3){
//                            CardRecordUser {}
//                            Spacer(modifier = Modifier.height(15.dp))
//                        }
//                    }
                }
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