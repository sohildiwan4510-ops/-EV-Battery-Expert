
package com.evbatteryexpert.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class PackCalculatorActivity : Activity() {

    private lateinit var voltageInput: EditText
    private lateinit var capacityInput: EditText
    private lateinit var seriesInput: EditText
    private lateinit var parallelInput: EditText
    private lateinit var cRateInput: EditText
    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.WHITE)
        }

        fun addLabel(text: String) {
            layout.addView(TextView(this).apply {
                this.text = text
                textSize = 16f
                setTextColor(Color.BLACK)
                setPadding(0, 14, 0, 5)
            })
        }

        fun addInput(hint: String): EditText {
            return EditText(this).apply {
                this.hint = hint
                textSize = 16f
                inputType = android.text.InputType.TYPE_CLASS_NUMBER or
                    android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
                layout.addView(this)
            }
        }

        layout.addView(TextView(this).apply {
            text = "EV Battery Expert - Pack Calculator"
            textSize = 22f
            setTextColor(Color.BLACK)
            setPadding(0, 0, 0, 20)
        })

        addLabel("Cell Nominal Voltage (V)")
        voltageInput = addInput("Example: 3.2")

        addLabel("Cell Capacity (Ah)")
        capacityInput = addInput("Example: 100")

        addLabel("Series Count (S)")
        seriesInput = addInput("Example: 4")

        addLabel("Parallel Count (P)")
        parallelInput = addInput("Example: 2")

        addLabel("Cell Continuous Discharge Rate (C)")
        cRateInput = addInput("Example: 1")

        layout.addView(Button(this).apply {
            text = "CALCULATE PACK"
            setOnClickListener { calculatePack() }
        })

        resultText = TextView(this).apply {
            textSize = 17f
            setTextColor(Color.BLACK)
            setPadding(0, 25, 0, 20)
        }
        layout.addView(resultText)

        layout.addView(TextView(this).apply {
            text = "Note: These are theoretical estimates only. Actual safe limits depend on the cell datasheet, BMS, temperature, connections and approved engineering design. Do not use these results alone to select components or operate a battery pack."
            textSize = 13f
            setTextColor(Color.DKGRAY)
            setPadding(0, 20, 0, 20)
        })

        scroll.addView(layout)
        setContentView(scroll)
    }

    private fun calculatePack() {
        try {
            val input = PackCalculationInput(
                cellNominalVoltageV = voltageInput.text.toString().toDouble(),
                cellCapacityAh = capacityInput.text.toString().toDouble(),
                seriesCount = seriesInput.text.toString().toInt(),
                parallelCount = parallelInput.text.toString().toInt(),
                cellContinuousDischargeRateC = cRateInput.text.toString().toDouble()
            )

            val result = PackCalculator.calculate(input)

            resultText.text = """
                PACK CALCULATION RESULT

                Pack Nominal Voltage:
                ${"%.2f".format(result.packNominalVoltageV)} V

                Pack Capacity:
                ${"%.2f".format(result.packCapacityAh)} Ah

                Nominal Energy:
                ${"%.2f".format(result.nominalEnergyWh)} Wh

                Energy:
                ${"%.3f".format(result.nominalEnergyKWh)} kWh

                Estimated Continuous Current:
                ${"%.2f".format(result.estimatedContinuousCurrentA)} A

                Estimated Continuous Power:
                ${"%.2f".format(result.estimatedContinuousPowerW)} W

                Estimated Power:
                ${"%.3f".format(result.estimatedContinuousPowerKW)} kW
            """.trimIndent()

        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Please enter valid positive values in all fields.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
