package com.example.controlasistenciaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ControlAsistenciaApp()
        }
    }
}

@Composable
fun ControlAsistenciaApp() {
    var nombre by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }
    var asistencia by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Curso: Desarrollo de Aplicaciones", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre del estudiante") })

        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = edad, onValueChange = { edad = it }, label = { Text("Edad") })

        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {
            val edadNum = edad.toIntOrNull()
            resultado = if (edadNum != null) {
                if (edadNum >= 18) "Estudiante $nombre es mayor de edad"
                else "Estudiante $nombre es menor de edad"
            } else "Por favor ingresa una edad válida"
        }) {
            Text("Verificar Edad")
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(text = resultado)

        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {
            asistencia = "✓ Asistencia registrada\nEstudiante: $nombre\nCurso: Desarrollo de Aplicaciones"
        }) {
            Text("Registrar Asistencia")
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(text = asistencia)
    }
}
