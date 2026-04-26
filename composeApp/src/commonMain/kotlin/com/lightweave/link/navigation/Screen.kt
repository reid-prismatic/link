package com.lightweave.link.navigation

sealed class Screen {
    data object Home : Screen()
    data class AppDetail(val packageId: String) : Screen()
}
