package com.example.calculadora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadora.ui.theme.CalculadoraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculadoraScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CalculadoraScreen(modifier: Modifier = Modifier) {

    var display by remember { mutableStateOf("0") }
    var numero1 by remember { mutableStateOf<Double?>(null) }
    var operador by remember { mutableStateOf<String?>(null) }
    var limparDisplay by remember { mutableStateOf(false) }

    fun onNumberClick(num: String) {
        display = if (display == "0" || limparDisplay) num else display + num
        limparDisplay = false
    }

    fun onOperatorClick(op: String) {
        numero1 = display.toDoubleOrNull()
        operador = op
        limparDisplay = true
    }

    fun onCalculate() {
        val n1 = numero1 ?: return
        val n2 = display.toDoubleOrNull() ?: return

        val result = when (operador) {
            "+" -> n1 + n2
            "-" -> n1 - n2
            "×" -> n1 * n2
            "÷" -> if (n2 != 0.0) n1 / n2 else "Erro"
            else -> display
        }

        display = result.toString()
        operador = null
        numero1 = null
    }

    fun onClear() {
        display = "0"
        operador = null
        numero1 = null
    }

    Column(
        modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // DISPLAY
        Text(
            text = display,
            fontSize = 48.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            textAlign = TextAlign.End
        )

        Spacer(modifier = Modifier.height(20.dp))

        // BOTÕES
        val botoes = listOf(
            listOf("7", "8", "9", "÷"),
            listOf("4", "5", "6", "×"),
            listOf("1", "2", "3", "-"),
            listOf("C", "0", "=", "+")
        )

        botoes.forEach { linha ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                linha.forEach { btn ->
                    Button(
                        onClick = {
                            when (btn) {
                                "C" -> onClear()
                                "=" -> onCalculate()
                                "+", "-", "×", "÷" -> onOperatorClick(btn)
                                else -> onNumberClick(btn)
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(70.dp)
                    ) {
                        Text(btn, fontSize = 24.sp)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CalculadoraPreview() {
    CalculadoraTheme {
        CalculadoraScreen()
    }
}