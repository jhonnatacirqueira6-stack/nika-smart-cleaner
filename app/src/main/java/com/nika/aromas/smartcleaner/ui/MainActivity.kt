package com.nika.aromas.smartcleaner.ui

import android.animation.ObjectAnimator
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView
import com.nika.aromas.smartcleaner.R
import com.nika.aromas.smartcleaner.cleaner.CacheCleaner
import com.nika.aromas.smartcleaner.memory.MemoryMonitor
import com.nika.aromas.smartcleaner.overlay.CandleOverlayService

class MainActivity : AppCompatActivity() {

    private lateinit var memoryMonitor: MemoryMonitor
    private lateinit var cacheCleaner: CacheCleaner

    private lateinit var tvRamUsagePercent: TextView
    private lateinit var tvRamDetails: TextView
    private lateinit var tvStatusBadge: TextView
    private lateinit var progressRam: ProgressBar
    private lateinit var tvCleanStatus: TextView
    private lateinit var btnOptimize: Button
    private lateinit var btnClean: Button
    private lateinit var btnOverlay: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        memoryMonitor = MemoryMonitor(this)
        cacheCleaner = CacheCleaner(this)

        tvRamUsagePercent = findViewById(R.id.tvRamUsagePercent)
        tvRamDetails = findViewById(R.id.tvRamDetails)
        tvStatusBadge = findViewById(R.id.tvStatusBadge)
        progressRam = findViewById(R.id.progressRam)
        tvCleanStatus = findViewById(R.id.tvCleanStatus)
        btnOptimize = findViewById(R.id.btnOptimize)
        btnClean = findViewById(R.id.btnClean)
        btnOverlay = findViewById(R.id.btnOverlay)

        updateMemoryDisplay(true)

        btnOptimize.setOnClickListener {
            // Animação de clique e feedback visual premium
            it.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
            }.start()

            val resultMsg = memoryMonitor.performSafeOptimization()
            updateMemoryDisplay(true)
            Toast.makeText(this, resultMsg, Toast.LENGTH_LONG).show()
        }

        btnClean.setOnClickListener {
            it.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
            }.start()

            val scan = cacheCleaner.scanSafeCache()
            val totalBytes = scan.sumOf { it.sizeBytes }
            val totalMb = totalBytes / (1024 * 1024)

            if (scan.isNotEmpty()) {
                val result = cacheCleaner.executeSafeCleanup()
                tvCleanStatus.text = "Limpeza Concluída: ${result.filesDeleted} arquivos removidos (~${result.bytesFreed / (1024 * 1024)} MB liberados)."
                Toast.makeText(this, "Caches temporários limpos com segurança!", Toast.LENGTH_SHORT).show()
            } else {
                tvCleanStatus.text = "Nenhum cache temporário pendente. O sistema está limpo."
                Toast.makeText(this, "Nenhum arquivo temporário encontrado.", Toast.LENGTH_SHORT).show()
            }
        }

        btnOverlay.setOnClickListener {
            checkOverlayPermissionAndStart()
        }
    }

    private fun updateMemoryDisplay(animateProgress: Boolean) {
        val status = memoryMonitor.getMemoryStatus()
        val totalMb = status.totalMemoryBytes / (1024 * 1024)
        val availMb = status.availableMemoryBytes / (1024 * 1024)
        val usedMb = status.usedMemoryBytes / (1024 * 1024)

        tvRamUsagePercent.text = "${status.usagePercent}%"
        tvRamDetails.text = "Em uso: $usedMb MB  •  Disponível: $availMb MB  •  Total: $totalMb MB"
        tvStatusBadge.text = status.healthState

        when (status.healthState) {
            "Normal" -> {
                tvStatusBadge.setBackgroundResource(R.drawable.bg_badge_normal)
            }
            "Atenção" -> {
                tvStatusBadge.setBackgroundResource(R.drawable.bg_badge_warning)
            }
            else -> {
                tvStatusBadge.setBackgroundResource(R.drawable.bg_badge_critical)
            }
        }

        if (animateProgress) {
            val animator = ObjectAnimator.ofInt(progressRam, "progress", progressRam.progress, status.usagePercent)
            animator.duration = 800
            animator.interpolator = AccelerateDecelerateInterpolator()
            animator.start()
        } else {
            progressRam.progress = status.usagePercent
        }
    }

    private fun checkOverlayPermissionAndStart() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (!Settings.canDrawOverlays(this)) {
                Toast.makeText(this, "Permissão necessária: Conceda 'Exibir sobre outros apps'.", Toast.LENGTH_LONG).show()
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
                return
            }
        }

        val serviceIntent = Intent(this, CandleOverlayService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent)
        } else {
            startService(serviceIntent)
        }
        Toast.makeText(this, "Vela Flutuante NIKA ativada!", Toast.LENGTH_SHORT).show()
    }
}
