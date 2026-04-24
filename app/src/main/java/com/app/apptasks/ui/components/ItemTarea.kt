package com.app.apptasks.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke // 1. IMPORTACIÓN NECESARIA
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp // Medida para el grosor
import androidx.compose.ui.unit.sp
import com.app.apptasks.data.local.TareaEntity
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue
import kotlin.math.sqrt

@Composable
fun ItemTarea(
    tarea: TareaEntity,
    onToggle: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val offsetX = remember { Animatable(0f) }
    var itemSize by remember { mutableStateOf(IntSize.Zero) }
    var isDeleted by remember { mutableStateOf(false) }

    val revealedPosition = -250f

    val colorDelTag = Color(tarea.tagColor.toLong())
    val grosorContorno = 1.dp

    AnimatedVisibility(
        visible = !isDeleted,
        exit = shrinkVertically(animationSpec = tween(300)) + fadeOut()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .onSizeChanged { itemSize = it }
                .pointerInput(Unit) {
                    detectTapGestures(
                        onTap = { tapOffset ->
                            val cutX = itemSize.width + offsetX.value
                            if (tapOffset.x > cutX && offsetX.value < -100f) {
                                isDeleted = true
                                onDelete()
                            } else {
                                onEdit()
                            }
                        },
                        onLongPress = { onEdit() }
                    )
                }
        ) {
            // Fondo rojo (Borrando)
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFFF44336)),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.padding(end = 24.dp).size(28.dp)
                )
            }

            // Capa frontal (enrollado)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen }
                    .draggable(
                        orientation = Orientation.Horizontal,
                        state = rememberDraggableState { delta ->
                            scope.launch {
                                val newValue = (offsetX.value + delta).coerceAtMost(0f)
                                offsetX.snapTo(newValue)
                            }
                        },
                        onDragStopped = {
                            scope.launch {
                                if (offsetX.value < -100f) offsetX.animateTo(revealedPosition, spring())
                                else offsetX.animateTo(0f, spring())
                            }
                        }
                    )
                    .drawWithContent {
                        val rollAmount = offsetX.value
                        val cutX = size.width + rollAmount
                        clipRect(right = cutX) { this@drawWithContent.drawContent() }
                        if (rollAmount < 0) {
                            val cylinderWidth = (sqrt(rollAmount.absoluteValue) * 4f).coerceAtLeast(1f)
                            drawRect(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(Color(0xFFB0B0B0), Color.White, Color(0xFFDEDEDE)),
                                    startX = cutX,
                                    endX = cutX + cylinderWidth
                                ),
                                topLeft = Offset(cutX, 0f),
                                size = Size(cylinderWidth, size.height)
                            )
                        }
                    }
            ) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                    border = BorderStroke(
                        width = grosorContorno,
                        color = colorDelTag.copy(alpha = 0.2f)
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Icono circular
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(
                                    if (tarea.completada) Color(0xFFE8F5E9)
                                    else colorDelTag.copy(alpha = 0.1f)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Assignment,
                                contentDescription = null,
                                tint = if (tarea.completada) Color(0xFF4CAF50) else colorDelTag,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        // Textos y Tag
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 16.dp)
                        ) {
                            // Cápsula del tag
                            Surface(
                                color = colorDelTag.copy(alpha = 0.1f),
                                shape = RoundedCornerShape(6.dp),
                                modifier = Modifier.padding(bottom = 4.dp)
                            ) {
                                Text(
                                    text = tarea.tagTexto.uppercase(),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = 0.5.sp
                                    ),
                                    color = colorDelTag,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }

                            Text(
                                text = tarea.titulo,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    textDecoration = if (tarea.completada) TextDecoration.LineThrough else null
                                ),
                                color = if (tarea.completada) Color.Gray else MaterialTheme.colorScheme.onSurface,
                                maxLines = 1
                            )
                        }

                        // Checkbox
                        Checkbox(
                            checked = tarea.completada,
                            onCheckedChange = { onToggle() },
                            colors = CheckboxDefaults.colors(
                                checkedColor = Color(0xFF4CAF50)
                            )
                        )
                    }
                }
            }
        }
    }
}