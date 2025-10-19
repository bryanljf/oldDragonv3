package com.olddragon.app.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EtapaMetodo(
    metodoSelecionado: Int,
    onMetodoSelect: (Int) -> Unit,
    onProximo: () -> Unit,
    onVoltar: () -> Unit
) {
    val metodos = listOf(
        "Clássico" to "3d6 na ordem fixa",
        "Heroico" to "4d6 descartando menor",
        "Aventureiro" to "3d6 distribuível"
    )

    Column(Modifier.fillMaxWidth().padding(16.dp)) {
        Text("Método de Distribuição", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        metodos.forEachIndexed { index, (nome, desc) ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .clickable { onMetodoSelect(index) },
                colors = CardDefaults.cardColors(
                    containerColor = if (metodoSelecionado == index)
                        MaterialTheme.colorScheme.primaryContainer
                    else
                        MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(nome, style = MaterialTheme.typography.titleLarge)
                    Text(desc, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        Spacer(Modifier.height(24.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            OutlinedButton(onClick = onVoltar) { Text("Voltar") }
            Button(onClick = onProximo) { Text("Gerar Atributos") }
        }
    }
}