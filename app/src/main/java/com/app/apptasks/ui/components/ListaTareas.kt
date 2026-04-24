package com.app.apptasks.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.app.apptasks.data.local.TareaEntity

@Composable
fun ListaTareas(
    tareas: List<TareaEntity>,
    onToggle: (TareaEntity) -> Unit,
    onDelete: (TareaEntity) -> Unit,
    onEdit: (TareaEntity) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = tareas,
            key = { it.id }
        ) { tarea ->
            ItemTarea(
                tarea = tarea,
                onToggle = { onToggle(tarea) },
                onDelete = { onDelete(tarea) },
                onEdit = { onEdit(tarea) }
            )
        }
    }
}