package com.example.calculadorapropinas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.calculadorapropinas.ui.theme.CalculadoraPropinasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraPropinasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Propina(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Propina(name: String, modifier: Modifier = Modifier) {
    var import by remember { mutableStateOf("") }
    Column(modifier = modifier
        .fillMaxSize()
        .padding(16.dp)) {
        OutlinedTextField(
            value = import,
            onValueChange = { import = it },
            label = { Text("Importe de la cuenta") },
            modifier = Modifier.fillMaxWidth(),
            suffix = { Text("€") },
            placeholder = {Text("10.0")},
            )
    }
}

@Preview(showBackground = true)
@Composable
fun PropinaPreview() {
    CalculadoraPropinasTheme {
        Propina("Android")
    }
}