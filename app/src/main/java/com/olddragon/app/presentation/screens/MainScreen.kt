package com.olddragon.app.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.olddragon.app.presentation.viewmodel.PersonagemViewModel
import com.olddragon.app.presentation.components.PersonagensSalvosScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: PersonagemViewModel) {
    var selectedTab by remember { mutableStateOf(0) }
    val state by viewModel.state.collectAsState()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Default.Add, "Criar") },
                    label = { Text("Criar") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Default.List, "Salvos") },
                    label = { Text("Salvos (${state.personagensSalvos.size})") }
                )
            }
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (selectedTab) {
                0 -> CriacaoPersonagemScreen(viewModel)
                1 -> PersonagensSalvosScreen(
                    personagens = state.personagensSalvos,
                    onDeletar = viewModel::deletarPersonagem
                )
            }
        }
    }
}