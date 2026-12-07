package com.nika.aromas.smartcleaner.cleaner

import android.content.Context
import java.io.File

data class CleanCandidate(
    val path: String,
    val category: String,
    val sizeBytes: Long,
    val isSafe: Boolean
)

data class CleanResult(
    val filesScanned: Int,
    val bytesFreed: Long,
    val filesDeleted: Int,
    val message: String
)

class CacheCleaner(private val context: Context) {

    // Lista explícita de proteção: diretórios que nunca devem ser tocados
    private val forbiddenDirs = listOf(
        "DCIM", "Pictures", "Movies", "Music", "Documents", "Download", "Android/data", "Android/obb"
    )

    fun scanSafeCache(): List<CleanCandidate> {
        val candidates = mutableListOf<CleanCandidate>()

        context.cacheDir?.let { dir ->
            collectSafeFiles(dir, "Cache Interno do App", candidates)
        }

        context.externalCacheDir?.let { dir ->
            collectSafeFiles(dir, "Cache Externo do App", candidates)
        }

        return candidates
    }

    private fun collectSafeFiles(dir: File, category: String, list: MutableList<CleanCandidate>) {
        if (!dir.exists() || !dir.isDirectory) return

        val absolutePath = dir.absolutePath
        if (forbiddenDirs.any { absolutePath.contains(it, ignoreCase = true) }) {
            return
        }

        val files = dir.listFiles() ?: return
        for (file in files) {
            if (file.isDirectory) {
                collectSafeFiles(file, category, list)
            } else {
                list.add(
                    CleanCandidate(
                        path = file.name, // Exibe apenas o nome seguro sem expor dados sensíveis
                        category = category,
                        sizeBytes = file.length(),
                        isSafe = true
                    )
                )
            }
        }
    }

    fun executeSafeCleanup(): CleanResult {
        var deletedCount = 0
        var freedBytes = 0L
        var scannedCount = 0

        val dirs = listOfNotNull(context.cacheDir, context.externalCacheDir)
        for (dir in dirs) {
            val result = deleteContentsSafely(dir)
            scannedCount += result.first
            deletedCount += result.second
            freedBytes += result.third
        }

        return CleanResult(
            filesScanned = scannedCount,
            bytesFreed = freedBytes,
            filesDeleted = deletedCount,
            message = "Limpeza controlada concluída. Arquivos pessoais (fotos, vídeos, downloads, documentos) não foram tocados."
        )
    }

    private fun deleteContentsSafely(dir: File): Triple<Int, Int, Long> {
        var scanned = 0
        var deleted = 0
        var freed = 0L

        if (!dir.exists() || !dir.isDirectory) return Triple(0, 0, 0L)
        if (forbiddenDirs.any { dir.absolutePath.contains(it, ignoreCase = true) }) {
            return Triple(0, 0, 0L)
        }

        val files = dir.listFiles() ?: return Triple(0, 0, 0L)
        for (file in files) {
            scanned++
            if (file.isDirectory) {
                val sub = deleteContentsSafely(file)
                scanned += sub.first
                deleted += sub.second
                freed += sub.third
                if (file.listFiles()?.isEmpty() == true) {
                    file.delete()
                }
            } else {
                val size = file.length()
                if (file.delete()) {
                    deleted++
                    freed += size
                }
            }
        }
        return Triple(scanned, deleted, freed)
    }
}
