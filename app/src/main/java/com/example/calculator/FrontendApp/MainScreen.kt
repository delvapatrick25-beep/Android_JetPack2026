package com.example.calculator.FrontendApp

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Arrangement
import com.example.calculator.logic.CalculatorLogic

@Composable
fun CalculatorApp() {

    var display by remember { mutableStateOf("0") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Bottom
    ) {

        Display(display)

        CalculatorButtons { value ->

            display = when (value) {
                "C" -> "0"
                "=" -> CalculatorLogic.calculate(display)
                else -> if (display == "0") value else display + value
            }
        }
    }
}

@Composable
fun CalculatorButtons(onClick: (String) -> Unit) {
    val buttons = listOf(
        listOf("7", "8", "9", "/"),
        listOf("4", "5", "6", "*"),
        listOf("1", "2", "3", "-"),
        listOf("0", "C", "=", "+"),
    )

    Column {
        buttons.forEach { row ->
            Row { row.forEach { btn ->
                    CalculatorButton(btn) {
                        onClick(btn) }
                }
        }
    }
    }

}