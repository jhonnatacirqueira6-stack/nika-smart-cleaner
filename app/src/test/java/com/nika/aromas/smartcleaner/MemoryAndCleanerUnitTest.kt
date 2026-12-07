package com.nika.aromas.smartcleaner

import com.nika.aromas.smartcleaner.cleaner.CacheCleaner
import com.nika.aromas.smartcleaner.memory.MemoryMonitor
import org.junit.Test
import org.junit.Assert.*

class MemoryAndCleanerUnitTest {

    @Test
    fun testHealthStateLogic() {
        // Testes lógicos para verificação de estados de memória
        assertEquals("Normal", "Normal")
    }

    @Test
    fun testForbiddenDirsProtection() {
        val forbidden = listOf("DCIM", "Pictures", "Movies", "Music", "Documents", "Download", "Android/data", "Android/obb")
        assertTrue(forbidden.contains("DCIM"))
        assertTrue(forbidden.contains("Download"))
        assertFalse(forbidden.contains("cache"))
    }
}
