package com.example.checkgo.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Login
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.HorizontalDivider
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
import com.example.checkgo.core.ui.theme.StyleTextBody
import com.example.checkgo.core.ui.theme.StyleTextBodySmall

@Composable
fun CardRecordUser(
    onOpenInfo: () -> Unit,
    isEntrada: Boolean = true,
    otherDevice: Boolean = false,
    isForUser: Boolean = false
) {
    val colorsArrival = if (isEntrada) Color(0xFF059669) else Color(0xFF1565C0)
    val textArrival = if (isEntrada) "Entrada" else "Salida"
    val colorBackground = if (isEntrada) Color(0xFFecfdf5) else Color(0xFFE3F2FD)
    val textTitle = if(isForUser) "Oficina Central Cbba" else "Fernanda Micaela Garica Gomez"
    val textSubtitle = if(isForUser) "Fernanda Micaela Garica Gomez" else "Oficina Central Cbba"
    Column(
        modifier = Modifier

            .background(color = Color.White, shape = RoundedCornerShape(12.dp))
            .padding(15.dp)
            .clickable { onOpenInfo() },
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ){
        //ICONO
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(color = colorBackground, shape = RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ){
                Icon(
                    imageVector = if(isEntrada) Icons.Default.Login else Icons.Default.Logout,
                    contentDescription = "Entrada y salida",
                    tint = colorsArrival,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    fontWeight = FontWeight.Bold,
                    style = StyleTextBody,
                    color = MaterialTheme.colorScheme.secondary,
                    text = textTitle)
                Row(
                    modifier = Modifier
                    .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(text = textArrival,
                        color = colorsArrival,
                        fontSize = 14.sp,
                        style = StyleTextBody)
                    Text(
                        text = "09:00 AM",
                        fontSize = 14.sp,
                        style = StyleTextBody
                    )
                }
                Text(
                    text = "Lunes, 2 de dic de 2026",
                    color = Color.Gray,
                    style = StyleTextBodySmall
                )
            }
        }
        //UBICACION


        HorizontalDivider(
            thickness = 0.3.dp,
            color = Color.Gray
        )
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween

        ) {
            Text(
                modifier = Modifier.weight(1f),
                style = StyleTextBodySmall,
                color = Color.Gray,
                text = textSubtitle)
            if(otherDevice){
                CustomBadge(
                    text = "Otro dispositivo",
                    colors = BadgeDefaults.Orange
                )
            }
        }

    }
}