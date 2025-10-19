package com.olddragon.app.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.olddragon.app.domain.classe.ClassePersonagem

@Composable
fun EtapaClasse(
    classeSelecionada: Int,
    classes: List<ClassePersonagem>,
    onClasseSelect: (Int) -> Unit,
    onCriar: () -> Unit,
    onVoltar: () -> Unit
) {
    Column(
        Modifier.fillMaxWidth().padding(16.dp).verticalScroll(rememberScrollState())
    ) {
        Text("Escolha sua Classe", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        classes.forEachIndexed { index, classe ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .clickable { onClasseSelect(index) },
                colors = CardDefaults.cardColors(
                    containerColor = if (classeSelecionada == index)
                        MaterialTheme.colorScheme.primaryContainer
                    else
                        MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(classe.nome, style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(8.dp))
                    Text("Dado de Vida: ${classe.dadoVida}")
                    Text("Atributo Principal: ${classe.atributoPrincipal}")

                    Spacer(Modifier.height(8.dp))
                    Text("Habilidades:", style = MaterialTheme.typography.labelMedium)
                    classe.obterHabilidadesEspeciais().take(3).forEach {
                        Text("  • $it", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            OutlinedButton(onClick = onVoltar) { Text("Voltar") }
            Button(onClick = onCriar) { Text("Criar Personagem") }
        }
    }
}