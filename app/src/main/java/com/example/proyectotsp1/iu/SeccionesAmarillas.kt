package com.example.proyectotsp1.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

@Composable
fun NotasScreen(viewModel: AppViewModel, onRegresar: () -> Unit) {
    val listaNotas by viewModel.notas.collectAsState(initial = emptyList())
    var t by remember { mutableStateOf("") }
    var c by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onRegresar) {
                Icon(Icons.Default.ArrowBack, "Atrás")
            }
            Text("Mis Notas", style = MaterialTheme.typography.headlineMedium)
        }

        OutlinedTextField(value = t, onValueChange = { t = it }, label = { Text("Título") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = c, onValueChange = { c = it }, label = { Text("Contenido") }, modifier = Modifier.fillMaxWidth())

        Button(
            onClick = { if(t.isNotBlank()) { viewModel.agregarNota(t, c); t = ""; c = "" } },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD54F), contentColor = Color.Black),
            modifier = Modifier.padding(vertical = 8.dp).fillMaxWidth()
        ) { Text("Guardar Nota") }

        LazyColumn {
            items(listaNotas) { nota ->
                Card(Modifier.padding(vertical = 4.dp).fillMaxWidth()) {
                    Row(Modifier.padding(12.dp)) {
                        Column(Modifier.weight(1f)) {
                            Text(nota.titulo, style = MaterialTheme.typography.titleMedium)
                            Text(nota.contenido)
                        }
                        IconButton(onClick = { viewModel.eliminarNota(nota) }) {
                            Icon(Icons.Default.Delete, "Borrar")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PendientesScreen(esMeta: Boolean, viewModel: AppViewModel, onRegresar: () -> Unit) {
    val items by viewModel.getPendientes(esMeta).collectAsState(initial = emptyList())
    var texto by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onRegresar) {
                Icon(Icons.Default.ArrowBack, "Atrás")
            }
            Text(text = if (esMeta) "Mis Metas" else "Tareas", style = MaterialTheme.typography.headlineMedium)
        }

        Row(Modifier.padding(vertical = 8.dp)) {
            OutlinedTextField(value = texto, onValueChange = { texto = it }, modifier = Modifier.weight(1f), label = { Text("Nueva") })
            IconButton(onClick = { if(texto.isNotBlank()) { viewModel.agregarPendiente(texto, esMeta); texto = "" } }) {
                Icon(Icons.Default.Add, "Agregar")
            }
        }

        LazyColumn {
            items(items) { item ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = item.estaTerminado, onCheckedChange = { viewModel.togglePendiente(item, it) })
                    Text(
                        text = item.descripcion,
                        modifier = Modifier.weight(1f),
                        style = TextStyle(textDecoration = if (item.estaTerminado) TextDecoration.LineThrough else TextDecoration.None)
                    )
                    IconButton(onClick = { viewModel.eliminarPendiente(item) }) {
                        Icon(Icons.Default.Delete, "Borrar", tint = Color.Red)
                    }
                }
            }
        }
    }
}