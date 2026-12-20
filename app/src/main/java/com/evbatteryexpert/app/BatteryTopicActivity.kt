package com.evbatteryexpert.app

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class BatteryTopicActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val topicId = requireNotNull(intent.getStringExtra(EXTRA_TOPIC_ID)) {
            "Missing battery topic ID"
        }
        val entry = requireNotNull(BatteryErrorCatalog.entries.find { it.id == topicId }) {
            "Unknown battery topic: $topicId"
        }
        val language = SearchLanguage.entries.getOrNull(
            intent.getIntExtra(EXTRA_LANGUAGE, SearchLanguage.ENGLISH.ordinal)
        ) ?: SearchLanguage.ENGLISH
        val copy = BatteryErrorCatalog.ui(language)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(24), dp(20), dp(32))
        }
        content.addView(Button(this).apply {
            text = copy.closeButton
            setOnClickListener { finish() }
        }, matchWidth())
        content.addView(
            TextView(this).apply {
                text = entry.title.forLanguage(language)
                textSize = 25f
                setTextColor(Color.BLACK)
                gravity = Gravity.CENTER
                setPadding(0, 0, 0, dp(12))
            },
            matchWidth()
        )
        addSection(content, copy.meaningHeading, listOf(entry.meaning.forLanguage(language)))
        addSection(content, copy.causesHeading, entry.causes.map { it.forLanguage(language) })
        addSection(
            content,
            copy.checkingProcedureHeading,
            entry.checks.map { it.forLanguage(language) },
            numbered = true
        )
        addPracticalSection(
            content,
            entry,
            KnowledgeSectionType.WORKING_PRINCIPLE,
            language,
            copy.workingPrincipleHeading
        )
        addPracticalSection(
            content,
            entry,
            KnowledgeSectionType.TOOLS,
            language,
            copy.toolsHeading
        )
        addPracticalSection(
            content,
            entry,
            KnowledgeSectionType.SAMPLE_READINGS,
            language,
            copy.sampleReadingsHeading
        )
        addPracticalSection(
            content,
            entry,
            KnowledgeSectionType.INTERPRETATION,
            language,
            copy.interpretationHeading
        )
        addSection(
            content,
            copy.troubleshootingHeading,
            entry.troubleshooting.map { it.forLanguage(language) }
        )
        addSection(
            content,
            copy.correctiveActionsHeading,
            entry.correctiveActions.map { it.forLanguage(language) }
        )
        addPracticalSection(
            content,
            entry,
            KnowledgeSectionType.VALIDATION,
            language,
            copy.validationHeading
        )
        val topicSafety = entry.practicalSections
            .firstOrNull { it.type == KnowledgeSectionType.SAFETY }
            ?.items
            .orEmpty()
            .map { it.forLanguage(language) }
        addSection(
            content,
            copy.safetyHeading,
            topicSafety + listOf(copy.safetyGuidance, copy.stopGuidance)
        )

        setContentView(ScrollView(this).apply {
            isFillViewport = true
            addView(content)
        })
    }

    private fun addPracticalSection(
        container: LinearLayout,
        entry: BatteryErrorEntry,
        type: KnowledgeSectionType,
        language: SearchLanguage,
        heading: String
    ) {
        val items = entry.practicalSections
            .firstOrNull { it.type == type }
            ?.items
            .orEmpty()
            .map { it.forLanguage(language) }
        if (items.isNotEmpty()) addSection(container, heading, items)
    }

    private fun addSection(
        container: LinearLayout,
        heading: String,
        items: List<String>,
        numbered: Boolean = false
    ) {
        if (items.isEmpty()) return
        val title = TextView(this).apply {
            text = heading
            textSize = 18f
            setTextColor(Color.BLACK)
            setPadding(0, dp(12), 0, dp(4))
        }
        container.addView(title, matchWidth())
        items.forEachIndexed { index, item ->
            container.addView(
                TextView(this).apply {
                    text = if (numbered) "${index + 1}. $item" else "- $item"
                    textSize = 16f
                    setTextColor(Color.DKGRAY)
                    setPadding(0, dp(3), 0, dp(6))
                },
                matchWidth()
            )
        }
    }

    private fun matchWidth() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
    )

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    companion object {
        const val EXTRA_TOPIC_ID = "com.evbatteryexpert.app.EXTRA_TOPIC_ID"
        const val EXTRA_LANGUAGE = "com.evbatteryexpert.app.EXTRA_LANGUAGE"
    }
}
