package com.example.laba2_bmu.data

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.example.laba2_bmu.Constants.SAFE_TOKEN_PREFS
import com.example.laba2_bmu.Constants.TOKEN
import androidx.core.content.edit
import com.example.laba2_bmu.Constants.ENCRYPTED_TOKEN_PATH

class SafeTokenStorage(context: Context) {
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val prefs = EncryptedSharedPreferences.create(
        context,
        SAFE_TOKEN_PREFS,
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun saveToken(token: String) {
        prefs.edit() { putString(TOKEN, token) }
    }

    fun readToken(): String {
        return prefs.getString(TOKEN, "") ?: ""
    }

    fun readEncryptedToken(context: Context): String {
        return try {
            val filePath = context.filesDir.parent + ENCRYPTED_TOKEN_PATH
            val file = java.io.File(filePath)
            if (!file.exists()) {
                return "Файл не найден"
            }

            val xml = file.readText()
            val regex = Regex("<string name=\"(.*?)\">(.*?)</string>")
            val matches = regex.findAll(xml)

            for (match in matches) {
                val key = match.groupValues[1]
                val value = match.groupValues[2]
                if (!key.contains("keyset")) {
                    return value
                }
            }

            "Токен не найден"

        } catch (e: Exception) {
            "Ошибка: ${e.message}"
        }
    }
}