package com.nika.aromas.smartcleaner.overlay

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.TextView
import com.nika.aromas.smartcleaner.R
import com.nika.aromas.smartcleaner.memory.MemoryMonitor

class CandleOverlayService : Service() {

    private var windowManager: WindowManager? = null
    private var candleView: View? = null
    private var panelView: View? = null
    private var isPanelOpen = false

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        showCandleOverlay()
    }

    private fun showCandleOverlay() {
        if (candleView != null) return

        val layoutParamsType = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        } else {
            WindowManager.LayoutParams.TYPE_PHONE
        }

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            layoutParamsType,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        )

        params.gravity = Gravity.TOP or Gravity.END
        params.x = 50
        params.y = 200

        candleView = LayoutInflater.from(this).inflate(R.layout.overlay_candle, null)

        candleView?.setOnClickListener {
            togglePanel()
        }

        try {
            windowManager?.addView(candleView, params)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun togglePanel() {
        if (isPanelOpen) {
            closePanel()
        } else {
            openPanel()
        }
    }

    private fun openPanel() {
        if (panelView != null) return

        val layoutParamsType = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        } else {
            WindowManager.LayoutParams.TYPE_PHONE
        }

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            layoutParamsType,
            WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
            PixelFormat.TRANSLUCENT
        )

        params.gravity = Gravity.CENTER

        panelView = LayoutInflater.from(this).inflate(R.layout.overlay_panel, null)

        val memoryMonitor = MemoryMonitor(this)
        val status = memoryMonitor.getMemoryStatus()

        val tvStatus = panelView?.findViewById<TextView>(R.id.tvOverlayStatus)
        val btnOptimize = panelView?.findViewById<Button>(R.id.btnOverlayOptimize)
        val btnClose = panelView?.findViewById<Button>(R.id.btnOverlayClose)

        tvStatus?.text = "NIKA Smart Cleaner\nRAM Usada: ${status.usagePercent}% (${status.healthState})"

        btnOptimize?.setOnClickListener {
            memoryMonitor.performSafeOptimization()
            tvStatus?.text = "Otimizado com sucesso!"
        }

        btnClose?.setOnClickListener {
            closePanel()
        }

        try {
            windowManager?.addView(panelView, params)
            isPanelOpen = true
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun closePanel() {
        panelView?.let {
            try {
                windowManager?.removeView(it)
            } catch (e: Exception) {
                e.printStackTrace()
            }
            panelView = null
        }
        isPanelOpen = false
    }

    override fun onDestroy() {
        super.onDestroy()
        closePanel()
        candleView?.let {
            try {
                windowManager?.removeView(it)
            } catch (e: Exception) {
                e.printStackTrace()
            }
            candleView = null
        }
    }
}
