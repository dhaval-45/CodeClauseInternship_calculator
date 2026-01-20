package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var displayTextView: TextView
    private var currentInput = ""
    private var lastResult = 0.0
    private var lastOperator = ""
    private var isNewOp = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        displayTextView = findViewById(R.id.displayTextView)

        val buttons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        )

        for (id in buttons) {
            findViewById<Button>(id).setOnClickListener { onNumberClick((it as Button).text.toString()) }
        }

        findViewById<Button>(R.id.btnAdd).setOnClickListener { onOperatorClick("+") }
        findViewById<Button>(R.id.btnMinus).setOnClickListener { onOperatorClick("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { onOperatorClick("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { onOperatorClick("÷") }

        findViewById<Button>(R.id.btnEquals).setOnClickListener { calculate() }
        findViewById<Button>(R.id.btnC).setOnClickListener { clear() }
        findViewById<Button>(R.id.btnPercent).setOnClickListener { percent() }
        findViewById<Button>(R.id.btnPlusMinus).setOnClickListener { plusMinus() }
    }

    private fun onNumberClick(number: String) {
        if (isNewOp) {
            displayTextView.text = ""
            isNewOp = false
        }
        var currentText = displayTextView.text.toString()
        if (number == "." && currentText.contains(".")) return
        if (currentText == "0" && number != ".") currentText = ""
        
        displayTextView.text = currentText + number
    }

    private fun onOperatorClick(operator: String) {
        lastResult = displayTextView.text.toString().toDoubleOrNull() ?: 0.0
        lastOperator = operator
        isNewOp = true
    }

    private fun calculate() {
        val secondOperand = displayTextView.text.toString().toDoubleOrNull() ?: 0.0
        val result = when (lastOperator) {
            "+" -> lastResult + secondOperand
            "-" -> lastResult - secondOperand
            "×" -> lastResult * secondOperand
            "÷" -> if (secondOperand != 0.0) lastResult / secondOperand else Double.NaN
            else -> secondOperand
        }
        
        displayTextView.text = if (result % 1 == 0.0) result.toInt().toString() else result.toString()
        isNewOp = true
        lastOperator = ""
    }

    private fun clear() {
        displayTextView.text = "0"
        lastResult = 0.0
        lastOperator = ""
        isNewOp = true
    }

    private fun percent() {
        val value = displayTextView.text.toString().toDoubleOrNull() ?: 0.0
        displayTextView.text = (value / 100).toString()
    }

    private fun plusMinus() {
        val value = displayTextView.text.toString().toDoubleOrNull() ?: 0.0
        val result = value * -1
        displayTextView.text = if (result % 1 == 0.0) result.toInt().toString() else result.toString()
    }
}
