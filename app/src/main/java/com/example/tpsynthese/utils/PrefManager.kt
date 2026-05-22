package com.example.tpsynthese.utils

import android.content.Context

class PrefManager(context : Context) {

    private val prefs = context.getSharedPreferences("myApp" , Context.MODE_PRIVATE)


    fun saveEmail(email : String){
        prefs.edit().putString("email", email).apply()
    }

    fun savePassword(pass : String){
        prefs.edit().putString("password" , pass)
    }
    fun setLoggedIn(value: Boolean) {
        prefs.edit().putBoolean("is_logged_in", value).apply()
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean("is_logged_in", false)
    }

    fun logout() {
        prefs.edit().clear().apply()
    }


}