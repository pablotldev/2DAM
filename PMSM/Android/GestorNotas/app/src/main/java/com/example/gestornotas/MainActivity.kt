package com.example.gestornotas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.gestornotas.ui.theme.GestorNotasTheme

data class Tarea(
    public enum: Enum<String> (
        ALTA, MEDIA, BAJA
    )

    val id: Int,
    val titulo: String,
    val prioridad: String,
    val completada: Boolean
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GestorTareas()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GestorTareas() {
    val listaTareas = remember {
        Tarea(1, "Repasar Compose", "Alta", )
    }
}

@Preview(showBackground = true)
@Composable
fun GestorTareasPreview() {
    GestorNotasTheme {
        GestorTareas()
    }
}