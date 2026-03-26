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