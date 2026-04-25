package com.lightweave.link.model

data class AppEntry(
    val name: String,
    val packageId: String,
    val environment: Environment = Environment.Production
)
