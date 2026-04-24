package com.app.apptasks.data.repository

import com.app.apptasks.data.local.TareaDao
import com.app.apptasks.data.local.TareaEntity
import kotlinx.coroutines.flow.Flow

class TareaRepository(private val dao: TareaDao) {

    val tareas: Flow<List<TareaEntity>> = dao.getTodas()

    suspend fun agregar(titulo: String, tag: String = "General", color: Int = 0xFF6200EE.toInt()) {
        dao.insertar(TareaEntity(titulo = titulo, tagTexto = tag, tagColor = color))
    }

    suspend fun toggleCompletada(tarea: TareaEntity) {
        dao.actualizar(tarea.copy(completada = !tarea.completada))
    }

    suspend fun eliminar(tarea: TareaEntity) {
        dao.eliminar(tarea)
    }

    suspend fun actualizar(tarea: TareaEntity) {
        dao.actualizar(tarea)
    }
}