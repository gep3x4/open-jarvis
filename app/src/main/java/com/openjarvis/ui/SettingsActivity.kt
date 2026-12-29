package com.openjarvis.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.openjarvis.llm.UniversalAdapter
import com.openjarvis.ui.settings.SettingsScreen
import com.openjarvis.ui.theme.OpenJarvisTheme

class SettingsActivity : ComponentActivity() {
    
    private lateinit var masterKey: MasterKey
    private lateinit var prefs: android.content.SharedPreferences
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        enableEdgeToEdge()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        
        masterKey = MasterKey.Builder(this)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()
        
        prefs = EncryptedSharedPreferences.create(
            this,
            "jarvis_encrypted_prefs",
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )

        val savedProvider = prefs.getString("provider_name", "Groq") ?: "Groq"
        val savedBaseUrl = prefs.getString("provider_base_url", "") ?: ""
        val savedApiKey = prefs.getString("provider_api_key", "") ?: ""
        val savedModel = prefs.getString("provider_model", "")?.takeIf { it.isNotBlank() }
            ?: UniversalAdapter.getDefaultModel(savedProvider)
        
        setContent {
            OpenJarvisTheme {
                SettingsScreen(
                    initialProvider = savedProvider,
                    initialBaseUrl = savedBaseUrl,
                    initialApiKey = savedApiKey,
                    initialModel = savedModel,
                    onNavigateBack = { finish() },
                    onSaveProvider = { name, baseUrl, apiKey, model ->
                        saveProviderSettings(name, baseUrl, apiKey, model)
                        Toast.makeText(this, "Settings saved ($name)", Toast.LENGTH_SHORT).show()
                    },
                    onTestConnection = { name, baseUrl, apiKey, model ->
                        saveProviderSettings(name, baseUrl, apiKey, model)
                        UniversalAdapter(this).testConnection()
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
    
    private fun saveProviderSettings(name: String, baseUrl: String, apiKey: String, model: String) {
        prefs.edit().apply {
            putString("provider_name", name.trim())
            putString("provider_base_url", baseUrl.trim())
            putString("provider_api_key", apiKey.trim())
            putString("provider_model", model.trim())
            apply()
        }
    }
}