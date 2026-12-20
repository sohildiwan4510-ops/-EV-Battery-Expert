package com.evbatteryexpert.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BatteryErrorCatalogTest {
    @Test
    fun eolSearchIsCaseInsensitiveAndMatchesPartialTerms() {
        assertEquals("eol-testing", BatteryErrorCatalog.search("EOL").single().id)
        assertEquals("eol-testing", BatteryErrorCatalog.search("eol testing").single().id)
        assertEquals("eol-testing", BatteryErrorCatalog.search("END-OF-LINE").single().id)
        assertEquals("eol-testing", BatteryErrorCatalog.search("line test").single().id)
    }

    @Test
    fun requestedBatteryTopicsCanBeFoundByTheirCommonNames() {
        val expectedByQuery = mapOf(
            "Under Voltage" to "under-voltage",
            "Over Voltage" to "over-voltage",
            "Delta V" to "delta-v",
            "Delta T" to "delta-t",
            "Delta B" to "delta-b",
            "BMS Fault" to "bms-error",
            "IMD Fault" to "imd-insulation",
            "Capacity Failure" to "capacity-low",
            "SOC Error" to "soc-error",
            "Temperature NTC" to "temperature-ntc",
            "EOL testing" to "eol-testing"
        )

        expectedByQuery.forEach { (query, expectedId) ->
            assertTrue(
                "Expected '$query' to find '$expectedId'",
                BatteryErrorCatalog.search(query).any { it.id == expectedId }
            )
        }
    }

    @Test
    fun searchSupportsCaseInsensitivePartialKeywords() {
        val ids = BatteryErrorCatalog.search("vOlTaG").map { it.id }

        assertTrue("under-voltage" in ids)
        assertTrue("over-voltage" in ids)
        assertFalse(BatteryErrorCatalog.search("   ").isNotEmpty())
    }

    @Test
    fun everyTopicHasAllDetailsInEverySupportedLanguage() {
        assertEquals(3, SearchLanguage.entries.size)
        BatteryErrorCatalog.entries.forEach { entry ->
            assertFalse(entry.checks.isEmpty())
            assertFalse(entry.troubleshooting.isEmpty())
            assertFalse(entry.correctiveActions.isEmpty())
            SearchLanguage.entries.forEach { language ->
                assertTrue(entry.meaning.forLanguage(language).isNotBlank())
                assertTrue(entry.causes.all { it.forLanguage(language).isNotBlank() })
                assertTrue(entry.checks.all { it.forLanguage(language).isNotBlank() })
                assertTrue(entry.troubleshooting.all { it.forLanguage(language).isNotBlank() })
                assertTrue(entry.correctiveActions.all { it.forLanguage(language).isNotBlank() })
            }
        }
    }
}
