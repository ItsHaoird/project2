package com.example.projectquiz371.data

import android.content.Context

class UserStore(ctx: Context) {
    private val prefs = ctx.getSharedPreferences("users", Context.MODE_PRIVATE)

    fun userExists(email: String): Boolean =
        prefs.getString("${email}_pw", null) != null

    fun registerUser(firstName: String, familyName: String, dob: String, email: String, password: String) {
        prefs.edit()
            .putString("${email}_pw", password)
            .putString("${email}_first", firstName)
            .putString("${email}_family", familyName)
            .putString("${email}_dob", dob)
            .apply()
    }

    fun login(email: String, password: String): Boolean {
        val saved = prefs.getString("${email}_pw", null) ?: return false
        return saved == password
    }
}
