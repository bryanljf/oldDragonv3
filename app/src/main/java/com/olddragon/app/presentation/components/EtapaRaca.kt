package com.olddragon.app.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.olddragon.app.domain.raca.Raca
import com.olddragon.app.domain.model.AtributosPersonagem

@Composable
fun EtapaRaca(
    racaSelecionada: Int,
    racas: List<Raca>,
    atributos: AtributosPersonagem?,
    onRacaSelect: (Int) -> Unit,
    onProximo: () -> Unit,
    onVoltar: () -> Unit
) {
    Column(
        Modifier.fillMaxWidth().padding(16.dp).verticalScroll(rememberScrollState())
    ) {
        Text("Escolha sua Raça", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        atributos?.let {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Atributos Gerados:", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("FOR: ${it.forca.valor}")
                            Text("DES: ${it.destreza.valor}")
                            Text("CON: ${it.constituicao.valor}")
                        }
                        Column {
                            Text("INT: ${it.inteligencia.valor}")
                            Text("SAB: ${it.sabedoria.valor}")
                            Text("CAR: ${it.carisma.valor}")
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        racas.forEachIndexed { index, raca ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .clickable { onRacaSelect(index) },
                colors = CardDefaults.cardColors(
                    containerColor = if (racaSelecionada == index)
                        MaterialTheme.colorScheme.primaryContainer
                    else
                        MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(raca.nome, style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(8.dp))
                    Text("Movimento: ${raca.movimento}m")
                    Text("Infravisão: ${if (raca.infravisao > 0) "${raca.infravisao}m" else "Não"}")

                    if (raca.modificadoresAtributos.isNotEmpty()) {
                        Spacer(Modifier.height(8.dp))
                        Text("Modificadores:", style = MaterialTheme.typography.labelMedium)
                        raca.modificadoresAtributos.forEach { (attr, mod) ->
                            Text("  ${attr}: ${if (mod >= 0) "+" else ""}$mod")
                        }
                    }

                    Spacer(Modifier.height(8.dp))
                    Text("Habilidades:", style = MaterialTheme.typography.labelMedium)
                    raca.obterHabilidadesEspeciais().take(3).forEach {
                        Text("  • $it", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            OutlinedButton(onClick = onVoltar) { Text("Voltar") }
            Button(onClick = onProximo) { Text("Próximo") }
        }
    }
}