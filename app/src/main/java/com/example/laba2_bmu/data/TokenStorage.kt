package com.example.laba2_bmu.data

import android.content.Context
import androidx.core.content.edit
import com.example.laba2_bmu.Constants.TOKEN
import com.example.laba2_bmu.Constants.TOKEN_PREFS

class TokenStorage(context: Context) {
    private val prefs = context.getSharedPreferences(TOKEN_PREFS, Context.MODE_PRIVATE)

    fun saveToken(token: String) {
        prefs.edit() { putString(TOKEN, token) }
    }

    fun readToken(): String {
        return prefs.getString(TOKEN, "") ?: ""
    }
}