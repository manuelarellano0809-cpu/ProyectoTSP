package com.example.proyectotsp1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.room.Room
import com.example.proyectotsp1.data.AppDatabase
import com.example.proyectotsp1.ui.*
import com.example.proyectotsp1.ui.theme.ProyectoTSP1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicialización de la base de datos Room
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "proyectotsp1-db"
        ).fallbackToDestructiveMigration().build()

        val viewModel = AppViewModel(db.appDao())

        setContent {
            ProyectoTSP1Theme {
                // Estado para controlar la navegación entre secciones
                var pantallaActual by remember { mutableStateOf("menu") }

                when (pantallaActual) {
                    "menu" -> MenuPrincipal(
                        onIrANotas = { pantallaActual = "notas" },
                        onIrATareas = { pantallaActual = "tareas" },
                        onIrAMetas = { pantallaActual = "metas" }
                    )
                    "notas" -> NotasScreen(
                        viewModel = viewModel,
                        onRegresar = { pantallaActual = "menu" }
                    )
                    "tareas" -> PendientesScreen(
                        esMeta = false,
                        viewModel = viewModel,
                        onRegresar = { pantallaActual = "menu" }
                    )
                    "metas" -> PendientesScreen(
                        esMeta = true,
                        viewModel = viewModel,
                        onRegresar = { pantallaActual = "menu" }
                    )
                }
            }
        }
    }
}