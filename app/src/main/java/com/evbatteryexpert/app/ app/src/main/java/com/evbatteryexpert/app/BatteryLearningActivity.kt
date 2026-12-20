
package com.evbatteryexpert.app

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class BatteryLearningActivity : Activity() {

    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)

        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(20), dp(18), dp(30))
        }

        scroll.addView(content)
        setContentView(scroll)

        showLessons()
    }

    private fun showLessons() {
        content.removeAllViews()

        addText("EV BATTERY EXPERT", 25f, Color.BLACK)
        addText("Complete Battery Learning Guide", 17f, Color.DKGRAY)

        addButton("Back to Home") {
            finish()
        }

        BatteryAdvancedGuide.lessons.forEach { lesson ->

            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(12), dp(10), dp(12), dp(10))
                setBackgroundColor(Color.rgb(240, 244, 248))
            }

            card.addView(TextView(this).apply {
                text = lesson.title
                textSize = 18f
                setTextColor(Color.BLACK)
            })

            card.addView(TextView(this).apply {
                text = "Level: ${lesson.level}"
                textSize = 14f
                setTextColor(Color.DKGRAY)
            })

            card.addView(Button(this).apply {
                text = "Open Lesson / પાઠ ખોલો"
                setOnClickListener {
                    showLesson(lesson.id)
                }
            })

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(12)
            }

            content.addView(card, params)
        }
    }

    private fun showLesson(id: String) {
        val lesson = BatteryAdvancedGuide.getLesson(id) ?: return

        content.removeAllViews()

        addButton("Back to Lessons / પાછા જાઓ") {
            showLessons()
        }

        addText(lesson.title, 23f, Color.BLACK)
        addText("Level: ${lesson.level}", 15f, Color.DKGRAY)

        addSection(
            "Explanation / સમજણ",
            listOf(lesson.explanation)
        )

        addSection(
            "Practical Checks / પ્રેક્ટિકલ ચેકિંગ",
            lesson.practicalChecks
        )

        addSection(
            "Formulas / ફોર્મ્યુલા",
            lesson.formulas
        )

        addSection(
            "Safety / સુરક્ષા",
            listOf(lesson.safety)
        )
    }

    private fun addSection(
        title: String,
        items: List<String>
    ) {
        addText(title, 19f, Color.BLACK)

        items.forEachIndexed { index, item ->
            addText(
                "${index + 1}. $item",
                16f,
                Color.DKGRAY
            )
        }
    }

    private fun addText(
        value: String,
        size: Float,
        color: Int
    ) {
        content.addView(TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            setPadding(0, dp(7), 0, dp(7))
        })
    }

    private fun addButton(
        label: String,
        action: () -> Unit
    ) {
        content.addView(Button(this).apply {
            text = label
            setOnClickListener {
                action()
            }
        })
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }
}
