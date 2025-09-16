package com.sunilthakor.inapplanguageswitcher

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.ui.platform.LocalGraphicsContext
import androidx.lifecycle.lifecycleScope
import com.sunilthakor.inapplanguageswitcher.ui.theme.InAppLanguageSwitcherTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class MainActivity : ComponentActivity() {
    private lateinit var languagePreference: LanguagePreference

    override fun attachBaseContext(newBase: Context) {
        val pref = LanguagePreference(newBase)
        val lang = runBlocking { pref.getLanguage.first() }
        val context = LocaleHelper.setLocale(newBase, lang)
        super.attachBaseContext(context)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        languagePreference = LanguagePreference(this)

        lifecycleScope.launch {
            val lang = languagePreference.getLanguage.first()
            LocaleHelper.setLocale(this@MainActivity, lang)
            Log.d("MainActivity", "Current language: $lang")

            setContent {
                InAppLanguageSwitcherTheme {
                    MainScreen(
                        onLanguageSelected = { selectedLang ->
                            lifecycleScope.launch {
                                languagePreference.setLanguage(selectedLang)
                                recreate() // Apply new language
                            }
                        }
                    )
                }
            }
        }
    }
}