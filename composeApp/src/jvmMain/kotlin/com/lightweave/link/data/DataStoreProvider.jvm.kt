package com.lightweave.link.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import okio.Path.Companion.toPath

actual fun createDataStore(): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath {
        "${System.getProperty("user.home")}/.lightweave/$DATA_STORE_FILE_NAME".toPath()
    }
