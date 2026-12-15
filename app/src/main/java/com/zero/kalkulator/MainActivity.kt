package com.zero.kalkulator

import android.os.Bundle
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var display: TextView
    private var currentInput = ""
    private var previousInput = ""
    private var operator: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(0xFF000000.toInt())
            setPadding(24, 24, 24, 24)
        }

        display = TextView(this).apply {
            textSize = 32f
            setTextColor(0xFFFFFFFF.toInt())
            gravity = Gravity.END
            text = "0"
        }
        root.addView(display)

        val buttons = arrayOf(
            arrayOf("7", "8", "9", "÷"),
            arrayOf("4", "5", "6", "×"),
            arrayOf("1", "2", "3", "-"),
            arrayOf("0", ".", "=", "+"),
            arrayOf("C", "⌫", "%", "/")
        )

        for (row in buttons) {
            val rowLayout = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                weightSum = 4f
            }
            for (buttonText in row) {
                val button = Button(this).apply {
                    text = buttonText
                    textSize = 20f
                    setBackgroundColor(0xFF333333.toInt())
                    setTextColor(0xFFFFFFFF.toInt())
                    layoutParams = LinearLayout.LayoutParams(
                        0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f
                    )
                    setOnClickListener { onButtonClick(buttonText) }
                }
                rowLayout.addView(button)
            }
            root.addView(rowLayout)
        }

        setContentView(root)
    }

    private fun onButtonClick(buttonText: String) {
        when (buttonText) {
            in "0123456789" -> currentInput += buttonText
            "." -> if (currentInput.isEmpty() || !currentInput.contains(".")) currentInput += buttonText
            in "+-×÷%" -> {
                if (currentInput.isNotEmpty()) {
                    previousInput = currentInput
                    currentInput = ""
                    operator = buttonText
                }
            }
            "=" -> {
                if (currentInput.isNotEmpty() && previousInput.isNotEmpty() && operator != null) {
                    currentInput = calculate(previousInput, currentInput, operator!!).toString()
                    previousInput = ""
                    operator = null
                }
            }
            "C" -> {
                currentInput = ""
                previousInput = ""
                operator = null
            }
            "⌫" -> if (currentInput.isNotEmpty()) currentInput = currentInput.dropLast(1)
            else -> return
        }
        display.text = if (currentInput.isEmpty()) "0" else currentInput
    }

    private fun calculate(a: String, b: String, op: String): Double {
        val numA = a.toDouble()
        val numB = b.toDouble()
        return when (op) {
            "+" -> numA + numB
            "-" -> numA - numB
            "×" -> numA * numB
            "÷" -> if (numB == 0.0) {
                Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show()
                return 0.0
            } else numA / numB
            "%" -> numA % numB
            else -> 0.0
        }
    }
}