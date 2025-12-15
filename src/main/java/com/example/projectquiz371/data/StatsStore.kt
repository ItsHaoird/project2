package com.example.projectquiz371.data

import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class StatsStore(ctx: Context) {

    private val prefs = ctx.getSharedPreferences("quiz_stats", Context.MODE_PRIVATE)

    fun appendResult(
        email: String,
        score: Int,
        total: Int,
        secondsLeft: Int
    ) {
        val timestamp = SimpleDateFormat(
            "yyyy-MM-dd HH:mm",
            Locale.getDefault()
        ).format(Date())

        val entry = "$timestamp | Score: $score/$total | Time left: ${secondsLeft}s"

        val prev = prefs.getString(email, "") ?: ""
        val updated = if (prev.isBlank()) entry else "$prev\n$entry"

        prefs.edit().putString(email, updated).apply()
    }

    fun getHistory(email: String): String {
        return prefs.getString(email, "No quiz history yet.") ?: ""
    }
}
