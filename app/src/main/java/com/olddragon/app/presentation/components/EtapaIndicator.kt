package com.olddragon.app.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EtapaIndicator(etapaAtual: Int) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        repeat(5) { index ->
            val etapa = index + 1
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = if (etapa <= etapaAtual)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("$etapa", color = MaterialTheme.colorScheme.onPrimary)
                    }
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    when (etapa) {
                        1 -> "Nome"
                        2 -> "Método"
                        3 -> "Raça"
                        4 -> "Classe"
                        5 -> "Ficha"
                        else -> ""
                    },
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}