package com.nika.aromas.smartcleaner.audit

import android.util.Log

object AuditLogger {
    private const val TAG = "NikaSmartCleaner"

    fun log(category: String, message: String) {
        Log.d(TAG, "[$category] $message")
    }
}
