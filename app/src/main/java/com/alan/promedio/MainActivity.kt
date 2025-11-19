package com.alan.promedio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.alan.promedio.ui.theme.PromedioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PromedioTheme {
                var showCalculator by remember { mutableStateOf(false) }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    if (showCalculator) {
                        CalculatorScreen(
                            modifier = Modifier.padding(innerPadding),
                            onBack = { showCalculator = false }
                        )
                    } else {
                        WelcomeScreen(
                            modifier = Modifier.padding(innerPadding),
                            onNavigate = { showCalculator = true }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun WelcomeScreen(modifier: Modifier = Modifier, onNavigate: () -> Unit) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Reemplaza "Alan&Julio" con tu nombre completo si es necesario
        Text(text = "Nombre del Alumno: Alan&Julio")
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = onNavigate) {
            Text(text = "Ir a Calcular Promedio")
        }
    }
}

@Composable
fun CalculatorScreen(modifier: Modifier = Modifier, onBack: () -> Unit) {
    var grade1 by remember { mutableStateOf("") }
    var grade2 by remember { mutableStateOf("") }
    var grade3 by remember { mutableStateOf("") }
    var grade4 by remember { mutableStateOf("") }
    var grade5 by remember { mutableStateOf("") }
    var averageResult by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Ingrese 5 Calificaciones")
        
        Spacer(modifier = Modifier.height(16.dp))

        GradeInput(value = grade1, onValueChange = { grade1 = it }, label = "Calificación 1")
        GradeInput(value = grade2, onValueChange = { grade2 = it }, label = "Calificación 2")
        GradeInput(value = grade3, onValueChange = { grade3 = it }, label = "Calificación 3")
        GradeInput(value = grade4, onValueChange = { grade4 = it }, label = "Calificación 4")
        GradeInput(value = grade5, onValueChange = { grade5 = it }, label = "Calificación 5")

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val g1 = grade1.toDoubleOrNull() ?: 0.0
            val g2 = grade2.toDoubleOrNull() ?: 0.0
            val g3 = grade3.toDoubleOrNull() ?: 0.0
            val g4 = grade4.toDoubleOrNull() ?: 0.0
            val g5 = grade5.toDoubleOrNull() ?: 0.0
            
            val average = (g1 + g2 + g3 + g4 + g5) / 5
            averageResult = "El promedio es: %.2f".format(average)
        }) {
            Text(text = "Calcular")
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        if (averageResult.isNotEmpty()) {
            Text(text = averageResult)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onBack) {
            Text(text = "Volver")
        }
    }
}

@Composable
fun GradeInput(value: String, onValueChange: (String) -> Unit, label: String) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.padding(vertical = 4.dp)
    )
}