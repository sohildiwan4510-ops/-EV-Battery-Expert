package com.evbatteryexpert.app

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var languageSelector: Spinner
    private lateinit var languageLabel: TextView
    private lateinit var searchField: EditText
    private lateinit var statusText: TextView
    private lateinit var resultsContainer: LinearLayout
    private lateinit var searchButton: Button
    private lateinit var titleText: TextView
    private lateinit var subtitleText: TextView
    private var language = SearchLanguage.ENGLISH
    private var currentResults: List<BatteryErrorEntry> = emptyList()
    private var hasSearched = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scrollView = ScrollView(this).apply {
            setBackgroundColor(Color.WHITE)
            isFillViewport = true
        }
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(24), dp(20), dp(24))
        }

        titleText = TextView(this).apply {
            textSize = 24f
            setTextColor(Color.BLACK)
            gravity = Gravity.CENTER
        }
        layout.addView(titleText, matchWidth())

        subtitleText = TextView(this).apply {
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, dp(4), 0, dp(16))
        }
        layout.addView(subtitleText, matchWidth())

        languageLabel = TextView(this).apply {
            textSize = 14f
            setTextColor(Color.DKGRAY)
            setPadding(0, dp(4), 0, dp(2))
        }
        layout.addView(languageLabel, matchWidth())

        languageSelector = Spinner(this)
        languageSelector.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            SearchLanguage.entries.map { it.displayName }
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
        layout.addView(languageSelector, matchWidth())

        searchField = EditText(this).apply {
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
            imeOptions = EditorInfo.IME_ACTION_SEARCH
            setSingleLine(true)
        }
        layout.addView(searchField, matchWidth())

        searchButton = Button(this)
        layout.addView(searchButton, matchWidth())

        statusText = TextView(this).apply {
            textSize = 16f
            setTextColor(Color.DKGRAY)
            setPadding(0, dp(12), 0, dp(8))
        }
        layout.addView(statusText, matchWidth())

        resultsContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        layout.addView(resultsContainer, matchWidth())

        scrollView.addView(layout)
        setContentView(scrollView)

        searchButton.setOnClickListener { performSearch() }
        searchField.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                performSearch()
                true
            } else {
                false
            }
        }
        languageSelector.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                language = SearchLanguage.entries[position]
                renderScreen()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) = Unit
        }
        renderScreen()
    }

    private fun performSearch() {
        currentResults = BatteryErrorCatalog.search(searchField.text.toString())
        hasSearched = true
        renderScreen()
        (getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager)
            .hideSoftInputFromWindow(searchField.windowToken, 0)
    }

    private fun renderScreen() {
        val copy = BatteryErrorCatalog.ui(language)
        titleText.text = copy.title
        subtitleText.text = copy.subtitle
        languageLabel.text = copy.languageLabel
        searchField.hint = copy.searchHint
        searchButton.text = copy.searchButton
        statusText.text = when {
            !hasSearched -> copy.initialMessage
            searchField.text.isBlank() -> copy.emptyMessage
            currentResults.isEmpty() -> copy.noMatchMessage
            else -> copy.resultCount(currentResults.size)
        }

        resultsContainer.removeAllViews()
        if (hasSearched && searchField.text.isNotBlank() && currentResults.isEmpty()) {
            addBodyText(resultsContainer, copy.noMatchHint)
        }
        if (hasSearched && currentResults.isNotEmpty()) {
            addBodyText(resultsContainer, copy.viewDetails)
        }
        currentResults.forEach { entry -> renderEntry(resultsContainer, entry, copy) }
    }

    private fun renderEntry(
        container: LinearLayout,
        entry: BatteryErrorEntry,
        copy: SearchUiCopy
    ) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(10), dp(12), dp(12))
            setBackgroundColor(Color.rgb(245, 247, 249))
            isClickable = true
            isFocusable = true
            contentDescription = "${entry.title.forLanguage(language)}. ${copy.viewDetails}"
        }
        addHeading(card, entry.title.forLanguage(language), 20f)
        addBodyText(card, entry.meaning.forLanguage(language))
        addBodyText(card, copy.viewDetails)
        card.setOnClickListener { showEntryDetails(entry, copy) }
        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            bottomMargin = dp(12)
        }
        container.addView(card, params)
    }

    private fun showEntryDetails(entry: BatteryErrorEntry, copy: SearchUiCopy) {
        val details = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), 0, dp(20), 0)
        }
        addSection(details, copy.meaningHeading, listOf(entry.meaning.forLanguage(language)))
        addSection(details, copy.causesHeading, entry.causes.map { it.forLanguage(language) })
        addSection(
            details,
            copy.checkingProcedureHeading,
            entry.checks.map { it.forLanguage(language) }
        )
        addSection(
            details,
            copy.troubleshootingHeading,
            entry.troubleshooting.map { it.forLanguage(language) }
        )
        addSection(
            details,
            copy.correctiveActionsHeading,
            entry.correctiveActions.map { it.forLanguage(language) }
        )
        addSection(details, copy.safetyHeading, listOf(copy.safetyGuidance, copy.stopGuidance))

        val scrollView = ScrollView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                minOf(dp(480), resources.displayMetrics.heightPixels - dp(180))
            )
            addView(details)
        }
        AlertDialog.Builder(this)
            .setTitle(entry.title.forLanguage(language))
            .setView(scrollView)
            .setPositiveButton(copy.closeButton, null)
            .create()
            .show()
    }

    private fun addSection(container: LinearLayout, heading: String, bullets: List<String>) {
        addHeading(container, heading, 16f)
        bullets.forEach { addBodyText(container, "- $it") }
    }

    private fun addHeading(container: LinearLayout, text: String, size: Float) {
        val view = TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(Color.BLACK)
            setPadding(0, dp(8), 0, dp(4))
        }
        container.addView(view, matchWidth())
    }

    private fun addBodyText(container: LinearLayout, text: String) {
        val view = TextView(this).apply {
            this.text = text
            textSize = 15f
            setTextColor(Color.DKGRAY)
            setPadding(0, dp(2), 0, dp(4))
        }
        container.addView(view, matchWidth())
    }

    private fun matchWidth() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
    )

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
