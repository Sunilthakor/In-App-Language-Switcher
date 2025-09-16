package com.sunilthakor.inapplanguageswitcher

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@Composable
fun MainScreen(onLanguageSelected: (String) -> Unit) {
    var selectedLang by remember { mutableStateOf("en") }
    val languages = listOf("en" to "English", "hi" to "हिंदी", "fr" to "Français")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = stringResource(R.string.hello_text),
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = stringResource(R.string.change_language),
            style = MaterialTheme.typography.bodyLarge
        )

        languages.forEach { (code, label) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = selectedLang == code,
                        onClick = {
                            selectedLang = code
                            onLanguageSelected(code)
                        }
                    )
                    .padding(8.dp)
            ) {
                RadioButton(selected = selectedLang == code, onClick = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = label)
            }
        }
    }
}