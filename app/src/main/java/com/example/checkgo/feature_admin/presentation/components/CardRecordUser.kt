package com.example.checkgo.feature_admin.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.LocationOn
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
import com.example.checkgo.core.ui.components.BadgeDefaults
import com.example.checkgo.core.ui.components.CustomBadge
import com.example.checkgo.core.ui.theme.StyleTextBody
import com.example.checkgo.core.ui.theme.StyleTextBodySmall

@Composable
fun CardRecordUser(
    onOpenInfo: () -> Unit
) {
    val badgeColorsArrival = if (true) BadgeDefaults.Green else BadgeDefaults.Yellow
    val badgeTextArrival = if (true) "Entrada" else "Salida"
    val otherDevice = true
    Column(
        modifier = Modifier

            .background(color = Color.White, shape = RoundedCornerShape(12.dp))
            .padding(15.dp)
            .clickable { onOpenInfo() }
        ,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ){
        //INICIALES, NOMBRE
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(70.dp)
                    .background(Color(0xFFecf2f7), shape = RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ){
                Text(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    text ="AC")
            }
            Spacer(modifier = Modifier.width(12.dp))
                Text(
                    modifier = Modifier.weight(1f),
                    fontWeight = FontWeight.SemiBold,
                    style = StyleTextBody,
                    color = MaterialTheme.colorScheme.secondary,
                    text = "Alan Jesus Caceres Medrano")
            Spacer(modifier = Modifier.width(12.dp))
            CustomBadge(
                text = badgeTextArrival,
                colors = badgeColorsArrival
            )
        }
        //UBICACION
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ){
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "location",
                tint = Color.Gray,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(3.dp))
            Text(
                style = StyleTextBodySmall,
                color= Color.Gray,
                text = "Av. Siempre viva 123")
        }

        HorizontalDivider(
            thickness = 0.3.dp,
            color = Color.Gray
        )

        //FECHA, HORA Y DISPOSITIVO
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ){
                Column(
                    modifier = Modifier.padding(start = 8.dp),
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = "Lunes, 2 de dic de 2026",
                        color = Color.Gray,
                        style = StyleTextBodySmall
                    )
                    Text(
                        text = "09:00 AM",
                        color = Color.Gray,
                        style = StyleTextBodySmall
                    )
                }
            }
            if(otherDevice){
                CustomBadge(
                    text = "Otro dispositivo",
                    colors = BadgeDefaults.Orange
                )
            }
        }
    }
}