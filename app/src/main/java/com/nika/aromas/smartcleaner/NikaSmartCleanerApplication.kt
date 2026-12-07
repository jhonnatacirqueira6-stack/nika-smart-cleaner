package com.nika.aromas.smartcleaner

import android.app.Application
import android.content.ComponentCallbacks2
import com.nika.aromas.smartcleaner.audit.AuditLogger

class NikaSmartCleanerApplication : Application(), ComponentCallbacks2 {

    @Volatile
    var lastTrimLevel: Int? = null
        private set

    override fun onCreate() {
        super.onCreate()
        AuditLogger.log("APP", "Aplicação inicializada")
    }

    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        lastTrimLevel = level
        if (level >= TRIM_MEMORY_RUNNING_LOW) {
            AuditLogger.log("MEMORY", "Sistema sinalizou pressão de memória (level=$level)")
        }
    }
}
