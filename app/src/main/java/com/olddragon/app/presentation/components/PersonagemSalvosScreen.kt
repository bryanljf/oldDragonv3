package com.olddragon.app.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.olddragon.app.data.entity.PersonagemEntity

@Composable
fun PersonagensSalvosScreen(
    personagens: List<PersonagemEntity>,
    onDeletar: (PersonagemEntity) -> Unit
) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Personagens Salvos", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        if (personagens.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Nenhum personagem salvo", style = MaterialTheme.typography.bodyLarge)
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(personagens) { personagem ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Row(
                            Modifier.fillMaxWidth().padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(personagem.nome, style = MaterialTheme.typography.titleLarge)
                                Text("${personagem.racaNome} ${personagem.classeNome}")
                                Spacer(Modifier.height(8.dp))
                                Text("PV: ${personagem.pontosVida} | CA: ${personagem.classeArmadura} | ATQ: +${personagem.baseAtaque}")
                            }
                            IconButton(onClick = { onDeletar(personagem) }) {
                                Icon(Icons.Default.Delete, "Excluir")
                            }
                        }
                    }
                }
            }
        }
    }
}