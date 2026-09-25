package com.sifre.yoneticisi.util

import android.content.Context

class PreferencesManager(context: Context) {
    private val prefs = context.getSharedPreferences("sifre_prefs", Context.MODE_PRIVATE)

    fun setLastLoginTime(time: Long) {
        prefs.edit().putLong("last_login_time", time).apply()
    }

    fun getLastLoginTime(): Long {
        return prefs.getLong("last_login_time", 0L)
    }

    fun clearAll() {
        prefs.edit().clear().apply()
    }
}
