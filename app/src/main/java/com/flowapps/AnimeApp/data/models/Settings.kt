package com.flowapps.AnimeApp.data.models

import kotlinx.serialization.Serializable

@Serializable
data class AppSettings(
    val darkMode: Boolean = true,
    val translate: Boolean = false,
    val showNSFW: Boolean = true,
)
