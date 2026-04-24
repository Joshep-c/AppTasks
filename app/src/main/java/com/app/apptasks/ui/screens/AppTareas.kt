package com.app.apptasks.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.app.apptasks.data.local.TareaEntity
import com.app.apptasks.ui.components.*
import com.app.apptasks.viewmodel.FiltroTarea // Importamos el enum del ViewModel
import com.app.apptasks.viewmodel.TareaViewModel

@Composable
fun AppTareas(viewModel: TareaViewModel) {
    // Observamos las tareas ya filtradas desde el ViewModel
    val tareas by viewModel.tareasFiltradas.collectAsState()
    val filtroActual by viewModel.filtroActual.collectAsState()
    val temaOscuro by viewModel.temaOscuro.collectAsState()

    var texto by remember { mutableStateOf("") }
    var tareaAEditar by remember { mutableStateOf<TareaEntity?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        // Cabecera
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Mis Tareas",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold
                )
                // Contador dinámico basado en las tareas actuales
                Text(
                    text = "${tareas.count { !it.completada }} pendientes",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
            IconButton(onClick = { viewModel.toggleTema() }) {
                Icon(
                    imageVector = if (temaOscuro) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
                    contentDescription = null
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        CampoTexto(
            valor = texto,
            onValorChange = { texto = it },
            label = "Escribe una tarea..."
        )
        Spacer(modifier = Modifier.height(8.dp))
        BotonPrimario("Añadir Tarea") {
            if (texto.isNotBlank()) {
                viewModel.agregar(texto)
                texto = ""
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Selector de Filtros (Chips)
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(FiltroTarea.values()) { filtro ->
                FilterChip(
                    selected = filtroActual == filtro,
                    onClick = { viewModel.setFiltro(filtro) },
                    label = { Text(filtro.titulo) },
                    shape = androidx.compose.foundation.shape.CircleShape,
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.primary
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Lista de tareas (Ya vienen filtradas desde el ViewModel)
        ListaTareas(
            tareas = tareas,
            onToggle = { viewModel.toggleCompletada(it) },
            onDelete = { viewModel.eliminar(it) },
            onEdit = { tareaAEditar = it }
        )
    }

    // Ventanita de Personalización
    if (tareaAEditar != null) {
        DialogoPersonalizarTarea(
            tarea = tareaAEditar!!,
            onDismiss = { tareaAEditar = null },
            onConfirm = { titulo, tag, color ->
                viewModel.editar(tareaAEditar!!, titulo, tag, color)
                tareaAEditar = null
            }
        )
    }
}