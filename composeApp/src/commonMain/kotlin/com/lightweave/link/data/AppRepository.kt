package com.lightweave.link.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.lightweave.link.model.AppEntry
import com.lightweave.link.model.Environment
import com.lightweave.link.storage.SharedFolder
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import lightweavelink.composeapp.generated.resources.Res

class AppRepository(
    private val dataStore: DataStore<Preferences>,
    private val sharedFolder: SharedFolder,
) {
    private val envKeys = registeredApps.associate { app ->
        app.packageId to stringPreferencesKey("env_${app.packageId.replace('.', '_')}")
    }

    fun observeApps(): Flow<List<AppEntry>> =
        dataStore.data.map { prefs ->
            registeredApps.map { app ->
                val key = envKeys[app.packageId]
                val saved = key?.let { prefs[it] }
                app.copy(environment = saved?.let { Environment.valueOf(it) } ?: Environment.Production)
            }
        }

    fun observeEnvironment(packageId: String): Flow<Environment> {
        val key = envKeys[packageId]
        return dataStore.data.map { prefs ->
            val saved = key?.let { prefs[it] }
            saved?.let { Environment.valueOf(it) } ?: Environment.Production
        }
    }

    suspend fun setEnvironment(packageId: String, environment: Environment) {
        val key = envKeys[packageId] ?: return
        dataStore.edit { prefs -> prefs[key] = environment.name }

        val config = firebaseConfig(packageId, environment) ?: return
        when (environment) {
            Environment.Staging -> {
                val bytes = Res.readBytes(config.resourcePath)
                sharedFolder.write(config.sharedFilename, bytes)
            }
            Environment.Production -> {
                sharedFolder.delete(config.sharedFilename)
            }
        }
    }
}
