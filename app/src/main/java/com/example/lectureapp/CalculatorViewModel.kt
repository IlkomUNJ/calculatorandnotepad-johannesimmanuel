package com.example.lectureapp

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import net.objecthunter.exp4j.ExpressionBuilder
import java.lang.Exception
import java.math.RoundingMode
import java.text.DecimalFormat

class CalculatorViewModel : ViewModel() {

    var expression = mutableStateOf("0")
        private set

    var mainDisplay = mutableStateOf("0")
        private set

    var isInverse = mutableStateOf(false)
        private set

    private var justCalculated = false

    private fun calculateExpression(): String {
        return try {
            val expressionString = expression.value
                .replace("ln(", "log(")
                .replace("log(", "log10(")

            val expression = ExpressionBuilder(expressionString).build()
            val eval = expression.evaluate()

            formatResult(eval)
        } catch (e: Exception) {
            "Error"
        }
    }

    private fun formatResult(number: Double): String {
        val scientificFormat = DecimalFormat("0.##E0")
        scientificFormat.roundingMode = RoundingMode.HALF_UP

        val normalFormat = DecimalFormat("#.#######")
        normalFormat.roundingMode = RoundingMode.HALF_UP
        normalFormat.maximumIntegerDigits = 8
        normalFormat.maximumFractionDigits = 7

        if (number > 99999999 || number < -9999999 || (number > -0.000001 && number < 0.000001 && number != 0.0)) {
            return scientificFormat.format(number)
        }

        return normalFormat.format(number)
    }


    fun toggleInverse() {
        isInverse.value = !isInverse.value
    }

    fun onButtonPress(symbol: String) {
        when (symbol) {
            "C" -> {
                expression.value = "0"
                mainDisplay.value = "0"
                isInverse.value = false
                justCalculated = false
            }
            "⌫" -> {
                if (!justCalculated) {
                    expression.value = expression.value.dropLast(1).ifEmpty { "0" }
                    mainDisplay.value = expression.value // Tampilan utama ikut berubah
                }
            }
            "=" -> {
                mainDisplay.value = calculateExpression()
                justCalculated = true
            }

            "inv" -> toggleInverse()
            "sin" -> {
                handleScientificFunction(if (isInverse.value) "asin(" else "sin(")
                isInverse.value = false
            }
            "cos" -> {
                handleScientificFunction(if (isInverse.value) "acos(" else "cos(")
                isInverse.value = false
            }
            "tan" -> {
                handleScientificFunction(if (isInverse.value) "atan(" else "tan(")
                isInverse.value = false
            }
            "ln" -> handleScientificFunction("ln(")
            "log" -> handleScientificFunction("log(")
            "sqrt" -> handleScientificFunction("sqrt(")
            "x!" -> handleScientificFunction("factorial(")
            "x^y" -> handleOperator("^")
            "1/x" -> handleScientificFunction("1/")
            "(" -> handleScientificFunction("(")
            ")" -> handleScientificFunction(")")

            "+", "-", "*", "/" -> handleOperator(symbol)
            else -> handleNumberOrDot(symbol)
        }
    }

    private fun handleOperator(operator: String) {
        if (justCalculated) {
            expression.value = mainDisplay.value + operator
            justCalculated = false
        } else {
            expression.value += operator
        }
        mainDisplay.value = expression.value
    }

    private fun handleNumberOrDot(symbol: String) {
        if (justCalculated) {
            expression.value = symbol
            justCalculated = false
        } else {
            if (expression.value == "0") {
                expression.value = symbol
            } else {
                expression.value += symbol
            }
        }
        mainDisplay.value = expression.value
    }

    private fun handleScientificFunction(func: String) {
        if (justCalculated) {
            // Mulai perhitungan baru
            expression.value = func
            justCalculated = false
        } else {
            if (expression.value == "0") {
                expression.value = func
            } else {
                expression.value += func
            }
        }
        mainDisplay.value = expression.value
    }
}