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
            "EOL testing" to "eol-testing",
            "LFP" to "cell-chemistry",
            "NMC" to "cell-chemistry",
            "LiFePO4" to "cell-chemistry",
            "cutoff voltage" to "cell-voltage",
            "series parallel" to "series-parallel-pack",
            "BMS selection" to "bms-selection",
            "air leak" to "air-leak-test",
            "Neware cycler" to "neware-cycle-test",
            "channel alarm" to "neware-cycle-test",
            "cell sorting" to "cell-ageing-assembly",
            "module making" to "cell-ageing-assembly",
            "Brilliance" to "brilliance-aging-calibration"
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
        assertEquals(19, BatteryErrorCatalog.entries.size)
        val requiredSections = KnowledgeSectionType.entries.toSet()
        BatteryErrorCatalog.entries.forEach { entry ->
            assertFalse(entry.checks.isEmpty())
            assertFalse(entry.troubleshooting.isEmpty())
            assertFalse(entry.correctiveActions.isEmpty())
            assertEquals(
                "Missing practical sections for ${entry.id}",
                requiredSections,
                entry.practicalSections.map { it.type }.toSet()
            )
            entry.practicalSections.forEach { section ->
                assertFalse("${entry.id} has an empty ${section.type} section", section.items.isEmpty())
            }
            SearchLanguage.entries.forEach { language ->
                assertTrue(entry.meaning.forLanguage(language).isNotBlank())
                assertTrue(entry.causes.all { it.forLanguage(language).isNotBlank() })
                assertTrue(entry.checks.all { it.forLanguage(language).isNotBlank() })
                assertTrue(entry.troubleshooting.all { it.forLanguage(language).isNotBlank() })
                assertTrue(entry.correctiveActions.all { it.forLanguage(language).isNotBlank() })
                entry.practicalSections.forEach { section ->
                    assertTrue(
                        "${entry.id} has untranslated ${section.type} content for $language",
                        section.items.all { it.forLanguage(language).isNotBlank() }
                    )
                }
            }
        }
    }

    @Test
    fun localizedTitlesAndPracticalContentAreSearchable() {
        assertEquals("series-parallel-pack", BatteryErrorCatalog.search("સીરિઝ પેરેલલ").single().id)
        assertEquals(
            "brilliance-aging-calibration",
            BatteryErrorCatalog.search("एजिंग मशीन").single().id
        )
        assertEquals("soc-error", BatteryErrorCatalog.search("current integration").single().id)
        assertEquals("air-leak-test", BatteryErrorCatalog.search("pressure decay").single().id)
    }
}
