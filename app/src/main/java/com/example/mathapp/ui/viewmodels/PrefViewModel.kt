package com.example.mathapp.ui.viewmodels

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import androidx.lifecycle.AndroidViewModel

// ViewModel to set preferences
class PrefViewModel(application: Application): AndroidViewModel(application) {
    private val sharedPreferences: SharedPreferences = application.getSharedPreferences("UserPreferences", Context.MODE_PRIVATE)

    fun setPref(preference: String, value: String) {
        sharedPreferences.edit().apply {
            putString(preference, value)
            apply()
        }
    }

    fun getPref(preference: String, default: String): String {
        return sharedPreferences.getString(preference, default) ?: default
    }
}