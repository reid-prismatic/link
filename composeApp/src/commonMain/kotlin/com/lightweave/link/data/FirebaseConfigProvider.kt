package com.lightweave.link.data

import com.lightweave.link.model.Environment

internal data class FirebaseConfig(
    val resourcePath: String,
    val sharedFilename: String,
)

// Resolved per-platform: "google-services.json" on Android/JVM, "GoogleService-Info.plist" on iOS
expect val platformConfigFilename: String

internal fun firebaseConfig(appId: String, env: Environment): FirebaseConfig? {
    val envKey = env.name.lowercase()
    val appKey = when (appId) {
        "com.lightweave.ravel" -> "ravel"
        else -> return null
    }
    return FirebaseConfig(
        resourcePath = "files/firebase/$appKey/$envKey/$platformConfigFilename",
        sharedFilename = "$appKey/$platformConfigFilename",
    )
}
