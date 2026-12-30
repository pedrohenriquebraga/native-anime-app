package com.flowapps.tsukiplay.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.flowapps.tsukiplay.ui.theme.TsukiPlayTheme

@Composable
fun SettingSwitchItemComponent(
    modifier: Modifier = Modifier,
    title: String = "Teste",
    enabled: Boolean = false,
    onUpdate: (enabled: Boolean) -> Unit = {},
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = title, color = MaterialTheme.colorScheme.onBackground)
        Switch(
            checked = enabled,
            onCheckedChange = { onUpdate(it) },
            colors = SwitchDefaults.colors(
                checkedIconColor = MaterialTheme.colorScheme.primary
            )
        )
    }
}


@Preview
@Composable
fun SettingSwitchItemPreview() {
    TsukiPlayTheme() {
        SettingSwitchItemComponent()
    }
}