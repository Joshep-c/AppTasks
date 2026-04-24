package com.app.apptasks.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.app.apptasks.data.local.TareaEntity
import com.app.apptasks.data.preferences.UserPreferences
import com.app.apptasks.data.repository.TareaRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

// Usaremos este ENUM en todo el proyecto
enum class FiltroTarea(val titulo: String) {
    TODAS("Todas"),
    PENDIENTES("Pendientes"),
    COMPLETADAS("Completadas")
}

class TareaViewModel(
    private val repository: TareaRepository,
    private val userPreferences: UserPreferences
) : ViewModel() {

    private val _filtroActual = MutableStateFlow(FiltroTarea.TODAS)
    val filtroActual: StateFlow<FiltroTarea> = _filtroActual

    // La lógica de filtrado se hace aquí para que sea eficiente
    val tareasFiltradas = repository.tareas.combine(_filtroActual) { lista, filtro ->
        when (filtro) {
            FiltroTarea.TODAS -> lista
            FiltroTarea.PENDIENTES -> lista.filter { !it.completada }
            FiltroTarea.COMPLETADAS -> lista.filter { it.completada }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val temaOscuro: StateFlow<Boolean> = userPreferences.temaOscuro
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    fun setFiltro(filtro: FiltroTarea) {
        _filtroActual.value = filtro
    }

    fun agregar(titulo: String) {
        viewModelScope.launch { repository.agregar(titulo) }
    }

    fun editar(tarea: TareaEntity, nuevoTitulo: String, nuevoTag: String, nuevoColor: Int) {
        viewModelScope.launch {
            repository.actualizar(
                tarea.copy(
                    titulo = nuevoTitulo,
                    tagTexto = nuevoTag,
                    tagColor = nuevoColor
                )
            )
        }
    }

    fun toggleCompletada(tarea: TareaEntity) {
        viewModelScope.launch { repository.toggleCompletada(tarea) }
    }

    fun eliminar(tarea: TareaEntity) {
        viewModelScope.launch { repository.eliminar(tarea) }
    }

    fun toggleTema() {
        viewModelScope.launch { userPreferences.toggleTema(temaOscuro.value) }
    }

    class Factory(
        private val repository: TareaRepository,
        private val userPreferences: UserPreferences
    ) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return TareaViewModel(repository, userPreferences) as T
        }
    }
}