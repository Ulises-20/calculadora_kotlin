package com.example.practica1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practica1.ui.theme.Practica1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica1Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CalculatorScreen()
                }
            }
        }
    }
}

@Composable
fun CalculatorScreen() {
    var display by remember { mutableStateOf("0") }
    var operand1 by remember { mutableStateOf("") }
    var operand2 by remember { mutableStateOf("") }
    var operator by remember { mutableStateOf("") }
    var isResult by remember { mutableStateOf(false) }

    fun onButtonClick(value: String) {
        if (value in listOf("+", "-", "×", "÷")) {
            if (operand1.isEmpty()) {
                operand1 = display
            }
            operator = value
            display = ""
        } else if (value == "=") {
            operand2 = display
            val result = try {
                when (operator) {
                    "+" -> operand1.toDouble() + operand2.toDouble()
                    "-" -> operand1.toDouble() - operand2.toDouble()
                    "×" -> operand1.toDouble() * operand2.toDouble()
                    "÷" -> if (operand2 != "0") operand1.toDouble() / operand2.toDouble() else "Error"
                    else -> operand2
                }
            } catch (e: Exception) { "Error" }
            display = result.toString()
            operand1 = ""
            operand2 = ""
            operator = ""
            isResult = true
        } else if (value == "C") {
            display = "0"
            operand1 = ""
            operand2 = ""
            operator = ""
            isResult = false
        } else {
            if (isResult) {
                display = value
                isResult = false
            } else {
                display = if (display == "0") value else display + value
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5)),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = display,
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            color = Color.Black
        )
        Column(modifier = Modifier.fillMaxWidth()) {
            val buttons = listOf(
                listOf("7", "8", "9", "÷"),
                listOf("4", "5", "6", "×"),
                listOf("1", "2", "3", "-"),
                listOf("C", "0", "=", "+")
            )
            for (row in buttons) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    for (btn in row) {
                        Button(
                            onClick = { onButtonClick(btn) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (btn in listOf("+", "-", "×", "÷", "=")) Color(0xFF90CAF9) else Color.White
                            ),
                            modifier = Modifier
                                .padding(8.dp)
                                .size(72.dp)
                        ) {
                            Text(
                                text = btn,
                                fontSize = 24.sp,
                                color = if (btn == "C") Color(0xFFD32F2F) else Color.Black
                            )
                        }
                    }
                }
            }
        }
    }
}