package com.example.proyectotsp1.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectotsp1.data.*
import kotlinx.coroutines.launch

class AppViewModel(private val dao: AppDao) : ViewModel() {
    val notas = dao.getNotas()

    fun agregarNota(titulo: String, contenido: String) {
        viewModelScope.launch { dao.insertarNota(Nota(titulo = titulo, contenido = contenido)) }
    }

    fun eliminarNota(nota: Nota) {
        viewModelScope.launch { dao.borrarNota(nota) }
    }

    fun getPendientes(esMeta: Boolean) = dao.getPendientes(esMeta)

    fun agregarPendiente(desc: String, esMeta: Boolean) {
        viewModelScope.launch { dao.insertarPendiente(ItemPendiente(descripcion = desc, esMeta = esMeta)) }
    }

    fun togglePendiente(item: ItemPendiente, completado: Boolean) {
        viewModelScope.launch { dao.actualizarPendiente(item.copy(estaTerminado = completado)) }
    }

    fun eliminarPendiente(item: ItemPendiente) {
        viewModelScope.launch { dao.borrarPendiente(item) }
    }
}