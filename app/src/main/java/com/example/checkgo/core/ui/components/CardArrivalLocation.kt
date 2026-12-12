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
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.checkgo.core.ui.theme.LightColorPrimary
import com.example.checkgo.core.ui.theme.StyleTextBody
import com.example.checkgo.core.ui.theme.StyleTextBodySmall

@Composable
fun CardArrivalLocation(
    locationName: String = "Desconocido",
    locationAddress: String = "Desconocido",
    arrivalOnly: Boolean = false,
    exitOnly: Boolean = false,
    arrivalAndDeparture: Boolean = false,
    onOpenInfo: () -> Unit,) {

    val textMode = when {
        arrivalOnly -> "Solo entrada"
        exitOnly -> "Solo salida"
        arrivalAndDeparture -> "Entrada y salida"
        else -> "Desconocido"
    }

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
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(color = Color(0xFFecf2f7), shape = RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ){
                Icon(
                    imageVector = Icons.Default.Business,
                    contentDescription = "Ubicacion",
                    tint = LightColorPrimary,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    fontWeight = FontWeight.Bold,
                    style = StyleTextBody,
                    color = MaterialTheme.colorScheme.secondary,
                    text = locationName)
                CustomBadge(
                    text = textMode,
                    colors = BadgeDefaults.Blue
                )
            }
        }
        //UBICACION
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically

        ) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Ubicacion",
                tint = Color.Gray,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = locationAddress,
                style = StyleTextBodySmall,
                color = Color.Gray
            )
        }

    }
}