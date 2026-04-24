package com.app.apptasks.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tareas")
data class TareaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val titulo: String,
    val completada: Boolean = false,
    val tagColor: Int = 0xFF6200EE.toInt(),
    val tagTexto: String = "General"
)