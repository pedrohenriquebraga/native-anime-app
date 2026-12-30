package com.flowapps.tsukiplay.data.models

import androidx.compose.material3.MaterialTheme
import kotlinx.serialization.Serializable

@Serializable
data class AppSettings(
    val darkMode: Boolean = true,
    val translate: Boolean = false,
    val showNSFW: Boolean = true,
)
