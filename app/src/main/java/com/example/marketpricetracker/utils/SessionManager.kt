package com.example.marketpricetracker.utils

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private var preferences: SharedPreferences =
        context.getSharedPreferences("MarketPricesPrefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_IS_LOGGED_IN = "isLoggedIn"
        private const val KEY_IS_ADMIN = "isAdmin"
        private const val KEY_USERNAME = "username"
    }

    fun loginUser(username: String, isAdmin: Boolean) {
        preferences.edit().apply {
            putBoolean(KEY_IS_LOGGED_IN, true)
            putBoolean(KEY_IS_ADMIN, isAdmin)
            putString(KEY_USERNAME, username)
            apply()
        }
    }

    fun logoutUser() {
        preferences.edit().apply {
            clear()
            apply()
        }
    }

    fun isLoggedIn(): Boolean = preferences.getBoolean(KEY_IS_LOGGED_IN, false)
    fun isAdmin(): Boolean = preferences.getBoolean(KEY_IS_ADMIN, false)
    fun getUsername(): String? = preferences.getString(KEY_USERNAME, null)
}