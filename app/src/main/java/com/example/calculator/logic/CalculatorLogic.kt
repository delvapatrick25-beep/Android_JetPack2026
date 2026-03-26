package com.example.calculator.logic

object CalculatorLogic {

    fun calculate(expression: String): String {
        return try {
            val result = eval(expression)
            if (result % 1.0 == 0.0) {
                result.toInt().toString()
            } else {
                result.toString()
            }
        } catch (e: Exception) {
            "Erreur"
        }
    }

    private fun eval(expr: String): Double {
        return try {
            val tokens = expr.split("+", "-", "*", "/")
            if (tokens.size == 2) {
                val a = tokens[0].trim().toDouble()
                val b = tokens[1].trim().toDouble()
                when {
                    expr.contains("+") -> a + b
                    expr.contains("-") -> a - b
                    expr.contains("*") -> a * b
                    expr.contains("/") -> if (b != 0.0) a / b else throw ArithmeticException("Div by 0")
                    else -> a
                }
            } else {
                expr.trim().toDouble()
            }
        } catch (e: Exception) {
            0.0
        }
    }
}
