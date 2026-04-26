package com.lightweave.link.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import com.lightweave.link.storage.ApplicationContextHolder
import okio.Path.Companion.toPath

actual fun createDataStore(): DataStore<Preferences> {
    val context = requireNotNull(ApplicationContextHolder.context) {
        "ApplicationContextHolder.init(context) must be called before DataStore is created"
    }
    return PreferenceDataStoreFactory.createWithPath {
        context.filesDir.resolve(DATA_STORE_FILE_NAME).absolutePath.toPath()
    }
}
