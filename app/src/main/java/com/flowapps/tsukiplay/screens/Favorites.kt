package com.flowapps.tsukiplay.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.flowapps.tsukiplay.components.SearchComponent
import com.flowapps.tsukiplay.ui.theme.TsukiPlayTheme

@Composable
fun FavoritesScreen(
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(vertical = 12.dp)
    ) {
        item {
            SearchComponent(
                onSearch = {},
                onClearSearch = {},
                onKeyboardSearch = {},
                onValueChange = {},
                searchQuery = ""
            )
        }


    }
}

@Preview(showBackground = true)
@Composable
fun FavoritesPreview() {
    TsukiPlayTheme() {
        FavoritesScreen()
    }
}