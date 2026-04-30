package com.example.proyectotsp1.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notas")
data class Nota(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val contenido: String
)

@Entity(tableName = "pendientes")
data class ItemPendiente(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val descripcion: String,
    val estaTerminado: Boolean = false,
    val esMeta: Boolean
)