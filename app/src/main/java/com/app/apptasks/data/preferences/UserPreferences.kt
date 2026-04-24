package com.app.apptasks.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

class UserPreferences(private val context: Context) {

    companion object {
        private val TEMA_OSCURO = booleanPreferencesKey("tema_oscuro")
    }

    val temaOscuro: Flow<Boolean> = context.dataStore.data
        .map { prefs -> prefs[TEMA_OSCURO] ?: false }

    suspend fun toggleTema(actual: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[TEMA_OSCURO] = !actual
        }
    }
}