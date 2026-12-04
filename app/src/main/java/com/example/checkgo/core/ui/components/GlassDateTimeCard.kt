package com.example.checkgo.core.ui.components

import android.os.Build
import android.os.SystemClock
import android.text.format.DateFormat
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.example.checkgo.core.ui.theme.StyleTextBody
import com.example.checkgo.core.ui.theme.StyleTextBodySmall
import com.example.checkgo.core.ui.theme.StyleTextTituloBody
import kotlinx.coroutines.delay
import java.time.Instant
import java.time.OffsetDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

@Composable
fun GlassDateTimeCard(
    dateTime: Instant,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 20.dp,
    contentColor: Color = Color.White,
    borderColor: Color = Color(0xFFE0E0E0).copy(alpha = 0.45f),
    showRegionInfo: Boolean = true
) {
    val locale = LocalConfiguration.current.locales[0]
    val is24Hour = DateFormat.is24HourFormat(LocalContext.current)

    // Los formatters se crean una vez y solo cambian si cambia el idioma o el formato 12/24 h
    val dateFormatter = remember(locale) {
        DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL).withLocale(locale)
    }
    val timeFormatter = remember(locale, is24Hour) {
        DateTimeFormatter.ofPattern(if (is24Hour) "HH:mm:ss" else "h:mm:ss a", locale)
    }

    val now by rememberTickingInstant(dateTime)
    val zone = ZoneId.systemDefault()
    val zoned = now.atZone(zone)

    // La fecha solo se recalcula cuando cambia el día, no cada segundo
    val dateText = remember(zoned.toLocalDate(), dateFormatter, locale) {
        dateFormatter.format(zoned).replaceFirstChar { it.titlecase(locale) }
    }
    val timeText = timeFormatter.format(zoned)

    val shape = RoundedCornerShape(cornerRadius)

    Column(
        modifier = modifier
            .clip(shape)
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.25f),
                        Color.White.copy(alpha = 0.08f)
                    )
                )
            )
            .border(width = 1.dp, color = borderColor, shape = shape)
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.CalendarToday,
                contentDescription = "Calendar",
                tint = Color.White,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = dateText,
                    style = StyleTextBody,
                    fontWeight = FontWeight.SemiBold,
                    color = contentColor
                )
                Text(
                    text = timeText,
                    style = StyleTextBody.copy(
                        fontFeatureSettings = "tnum"
                    ),
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFFbfdbfe)
                )
            }
        }
        HorizontalDivider(
            thickness = 1.dp,
            color = borderColor
        )
        if (showRegionInfo) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ){
                Icon(
                    imageVector = Icons.Default.Language,
                    contentDescription = "Language",
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "${locale.toLanguageTag()} · ${zone.id}",
                    style= StyleTextBody,
                    color = contentColor.copy(alpha = 0.7f)
                )
            }

        }
    }
}

@Composable
private fun rememberTickingInstant(reference: Instant): State<Instant> {
    val lifecycleOwner = LocalLifecycleOwner.current
    return produceState(initialValue = reference, reference, lifecycleOwner) {
        val baseElapsed = SystemClock.elapsedRealtime()
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            while (true) {
                val current = reference.plusMillis(SystemClock.elapsedRealtime() - baseElapsed)
                value = current
                delay(1000L - (current.toEpochMilli() % 1000L))
            }
        }
    }
}

fun String.toInstantOrNull(): Instant? =
    runCatching { OffsetDateTime.parse(this).toInstant() }.getOrNull()