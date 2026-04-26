package com.lightweave.link.data

import com.lightweave.link.model.AppEntry
import com.lightweave.link.model.Environment

val registeredApps: List<AppEntry> = listOf(
    AppEntry(
        name = "LightWeave Ravel",
        packageId = "com.lightweave.ravel",
        environment = Environment.Production,
    )
)
