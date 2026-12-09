package com.example.checkgo.feature_admin.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.checkgo.core.data.dto.UserResponseDto
import com.example.checkgo.core.ui.theme.DarkTextColorSecundario
import com.example.checkgo.core.ui.theme.LightTextColorSecundario
import com.example.checkgo.core.ui.theme.StyleTextTituloBody
import androidx.compose.runtime.rememberCoroutineScope
import com.example.checkgo.core.ui.components.BadgeDefaults
import com.example.checkgo.core.ui.components.CustomBadge
import com.example.checkgo.core.ui.components.CustomButton
import com.example.checkgo.core.ui.theme.DarkTextColorPrincipal
import com.example.checkgo.core.ui.theme.LightColorPrimary
import com.example.checkgo.core.ui.theme.LightColorSecondary
import com.example.checkgo.core.ui.theme.LightTextColorPrincipal
import com.example.checkgo.core.ui.theme.StyleTextBody
import com.example.checkgo.core.ui.theme.StyleTextLabelInput
import com.example.checkgo.core.ui.theme.StyleTextTituloHeader
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoUserBottomSheet(
    user: UserResponseDto,
    onDismissRequest: () -> Unit,
    onEditClick: () -> Unit
) {
    val modoOscuro = isSystemInDarkTheme()
    val circleBackground = Color(0xFFEEEEEE)
    val scope = rememberCoroutineScope()

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val badgeColors = if (user.active) BadgeDefaults.Green else BadgeDefaults.Gray
    val badgeText = if (user.active) "Activo" else "Inactivo"

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        // color fondo semitransparente
        scrimColor = Color.Black.copy(alpha = 0.5f),
        containerColor = Color.White,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Icono de usuario
                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .clip(CircleShape)
                        .background(circleBackground),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        text = user.initials
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    //NOMBRE DE USUARIO
                    Text(
                        text = user.fullname,
                        style = StyleTextTituloHeader,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                    //BADGE
                    CustomBadge(
                        text = badgeText,
                        colors = badgeColors
                    )
                }
            }

            //DATOS DEL USUARIO
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column() {
                    Text(text = "Usuario: ",
                       style= StyleTextLabelInput,
                        color = if(modoOscuro) DarkTextColorSecundario  else LightTextColorSecundario,
                    )
                    Text(
                        text = user.userName,
                        fontWeight = FontWeight.Medium,
                        color = if(modoOscuro) DarkTextColorPrincipal  else LightColorSecondary,
                    )
                }
                Column() {
                    Text(text = "Rol: ",
                        style= StyleTextLabelInput,
                        color = if(modoOscuro) DarkTextColorSecundario  else LightTextColorSecundario,
                        )
                    Text(
                        text = user.rol,
                        fontWeight = FontWeight.Medium,
                        color = if(modoOscuro) DarkTextColorPrincipal  else LightColorSecondary,
                    )
                }

            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(text = "Email: ",
                    style= StyleTextLabelInput,
                    color = if(modoOscuro) DarkTextColorSecundario  else LightTextColorSecundario,
                    )
                Text(
                    text = user.email?: "N/A",
                    fontWeight = FontWeight.Medium,
                    color = if(modoOscuro) DarkTextColorPrincipal  else LightColorSecondary,
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(text = "Id instalación: ",
                    style= StyleTextLabelInput,
                    color = if(modoOscuro) DarkTextColorSecundario  else LightTextColorSecundario,
                    )
                Text(
                    text = user.androidId?:"N/A",
                    fontWeight = FontWeight.Medium,
                    color = if(modoOscuro) DarkTextColorPrincipal  else LightColorSecondary,
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            //BOTON PARA EDITAR
            CustomButton(
                text = "Editar información",
                onClick = {
                    scope.launch { sheetState.hide() }
                        .invokeOnCompletion {
                            // se ejecuta cuando la animación de cierre terminó
                            onDismissRequest()   // limpia el estado en el ViewModel
                            onEditClick()
                        }
                }
            )
            Spacer(modifier = Modifier.height(26.dp))
        }
    }
}