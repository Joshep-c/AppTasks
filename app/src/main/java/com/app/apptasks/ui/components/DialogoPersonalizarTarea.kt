package com.app.apptasks.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.apptasks.data.local.TareaEntity

@Composable
fun DialogoPersonalizarTarea(
    tarea: TareaEntity,
    onDismiss: () -> Unit,
    onConfirm: (String, String, Int) -> Unit
) {
    // Estados temporales para la edición
    var nuevoTitulo by remember { mutableStateOf(tarea.titulo) }
    var nuevoTagTexto by remember { mutableStateOf(tarea.tagTexto) }
    var colorSeleccionado by remember { mutableStateOf(tarea.tagColor) }

    // Paleta de colores estilo "Chat.kt" (tonos pastel y vivos)
    val coloresPaleta = listOf(
        0xFF6200EE, // Púrpura
        0xFFF44336, // Rojo
        0xFF4CAF50, // Verde
        0xFF2196F3, // Azul
        0xFFFF9800, // Naranja
        0xFF9C27B0  // Violeta
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(28.dp), // Bordes muy redondeados tipo ventana moderna
        title = {
            Text(
                text = "Personalizar Tarea",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Campo para el Título
                OutlinedTextField(
                    value = nuevoTitulo,
                    onValueChange = { nuevoTitulo = it },
                    label = { Text("¿Qué hay que hacer?") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                // Campo para el Tag (La etiqueta visual)
                OutlinedTextField(
                    value = nuevoTagTexto,
                    onValueChange = { nuevoTagTexto = it },
                    label = { Text("Etiqueta (Ej: Trabajo, Casa, Urgente)") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                // Selector de Color (Burbujas de color)
                Column {
                    Text(
                        text = "Color de la etiqueta",
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        coloresPaleta.forEach { colorInt ->
                            val color = Color(colorInt.toLong())
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(color)
                                    .border(
                                        width = if (colorSeleccionado == colorInt.toInt()) 3.dp else 0.dp,
                                        color = MaterialTheme.colorScheme.outline,
                                        shape = CircleShape
                                    )
                                    .clickable { colorSeleccionado = colorInt.toInt() }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(nuevoTitulo, nuevoTagTexto, colorSeleccionado) },
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}