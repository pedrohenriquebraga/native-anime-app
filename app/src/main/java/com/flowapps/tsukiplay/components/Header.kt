package com.flowapps.tsukiplay.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.flowapps.tsukiplay.ui.theme.TsukiPlayTheme

@Composable
fun HeaderComponent(
    modifier: Modifier = Modifier,
    title: String = "Teste",
    showBack: Boolean = false,
    isTransparent: Boolean = false,
    onBack: () -> Unit = {}
) {

    val contentColor = if (isTransparent) Color.White else MaterialTheme.colorScheme.onSurface

    val backgroundModifier = if (isTransparent) {
        Modifier.background(
            Brush.verticalGradient(
                colors = listOf(
                    MaterialTheme.colorScheme.background.copy(alpha = 1f),
                    Color.Transparent
                ),
            )
        )
    } else {
        Modifier.background(MaterialTheme.colorScheme.surfaceContainer)
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .then(backgroundModifier)
            .statusBarsPadding()
            .padding(all = if (!showBack) 18.dp else 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (showBack) {
            IconButton(
                onClick = onBack,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Botão de voltar",
                    tint = MaterialTheme.colorScheme.onSurface,
                    modifier = modifier.size(25.dp)
                )
            }
        }
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = if (!showBack) Alignment.CenterHorizontally else Alignment.Start
        ) {
            Text(
                text = title,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 18.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Preview
@Composable
fun HeaderComponentPreview() {
    TsukiPlayTheme {
        HeaderComponent()
    }
}
