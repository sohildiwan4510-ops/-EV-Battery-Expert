package com.evbatteryexpert.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.EditText
import android.widget.Button

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 40, 30, 30)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "EV BATTERY EXPERT"
        title.textSize = 26f
        title.setTextColor(Color.BLACK)
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Battery Testing & Troubleshooting"
        subtitle.textSize = 16f
        subtitle.gravity = Gravity.CENTER
        layout.addView(subtitle)

        val search = EditText(this)
        search.hint = "Enter Battery Error / EOL Code"
        layout.addView(search)

        val button = Button(this)
        button.text = "SEARCH ERROR"
        layout.addView(button)

        val info = TextView(this)
        info.text = "LFP | NMC | BMS | Delta V | Delta T | EOL"
        info.textSize = 16f
        info.setTextColor(Color.DKGRAY)
        layout.addView(info)

        setContentView(layout)
    }
}
