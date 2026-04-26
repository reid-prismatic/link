package com.lightweave.link.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

internal const val DATA_STORE_FILE_NAME = "lightweave_link.preferences_pb"

expect fun createDataStore(): DataStore<Preferences>

// Singleton — DataStore must not be created more than once per process.
val appDataStore: DataStore<Preferences> by lazy { createDataStore() }
