package com.lightweave.link.data

import com.lightweave.link.storage.SharedFolder

object AppDependencies {
    val sharedFolder: SharedFolder by lazy { SharedFolder() }
    val repository: AppRepository by lazy { AppRepository(appDataStore, sharedFolder) }
}
