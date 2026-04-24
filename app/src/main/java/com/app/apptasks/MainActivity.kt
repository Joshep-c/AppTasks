package com.app.apptasks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.app.apptasks.data.local.AppDatabase
import com.app.apptasks.data.preferences.UserPreferences
import com.app.apptasks.data.repository.TareaRepository
import com.app.apptasks.ui.screens.AppTareas
import com.app.apptasks.viewmodel.TareaViewModel
import com.app.apptasks.ui.theme.AppTasksTheme


class MainActivity : ComponentActivity() {

    private val viewModel: TareaViewModel by viewModels {
        val dao = AppDatabase.getInstance(applicationContext).tareaDao()
        val repository = TareaRepository(dao)
        val preferences = UserPreferences(applicationContext)
        TareaViewModel.Factory(repository, preferences)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val temaOscuro by viewModel.temaOscuro.collectAsState()

            AppTasksTheme(temaOscuro = temaOscuro) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppTareas(viewModel = viewModel)
                }
            }
        }
    }
}