package com.sunilthakor.inapplanguageswitcher

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore("settings")

class LanguagePreference(private val context: Context) {
    companion object {
        val SELECTED_LANGUAGE = stringPreferencesKey("selected_language")
    }

    val getLanguage: Flow<String> = context.dataStore.data
        .map { prefs -> prefs[SELECTED_LANGUAGE] ?: "en" }

    suspend fun setLanguage(language: String) {
        context.dataStore.edit { prefs ->
            prefs[SELECTED_LANGUAGE] = language
        }
    }
}