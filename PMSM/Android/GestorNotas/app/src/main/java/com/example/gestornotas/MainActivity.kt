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
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.gestornotas.ui.theme.GestorNotasTheme

data class Tarea(
    val id: Int,
    val titulo: String,
    val prioridad: Prioridad,
    val completada: Boolean
) {
    public enum class Prioridad {
        ALTA, MEDIA, BAJA
    }
}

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
        Tarea(1, "Repasar Compose", Tarea.Prioridad.ALTA, false)
        Tarea(2, "Dormir", Tarea.Prioridad.MEDIA, true)
        Tarea(3, "Entregar Práctica 2", Tarea.Prioridad.ALTA, false)
    }

    var mostrarDialogo by rememberSaveable { mutableStateOf(false) } }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Gestor de Tareas",
                        fontWeight = FontWeight.Bold
                    )
                },
                TopAppBarDefaults.topAppBarColors()
            )
        }
    ) { }
}

@Preview(showBackground = true)
@Composable
fun GestorTareasPreview() {
    GestorNotasTheme {
        GestorTareas()
    }
}