package com.olddragon.app.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.olddragon.app.domain.model.Personagem

@Composable
fun EtapaFicha(
    personagem: Personagem?,
    onSalvar: () -> Unit,
    onReiniciar: () -> Unit
) {
    personagem?.let { p ->
        Column(
            Modifier.fillMaxWidth().padding(16.dp).verticalScroll(rememberScrollState())
        ) {
            Text("Personagem Criado!", style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(24.dp))

            Card(
                Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(p.nome, style = MaterialTheme.typography.headlineMedium)
                    Text("${p.raca.nome} ${p.classe.nome}", style = MaterialTheme.typography.titleLarge)

                    HorizontalDivider(Modifier.padding(vertical = 16.dp))

                    Text("ATRIBUTOS", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("FOR: ${p.atributos.forca}")
                            Text("DES: ${p.atributos.destreza}")
                            Text("CON: ${p.atributos.constituicao}")
                        }
                        Column {
                            Text("INT: ${p.atributos.inteligencia}")
                            Text("SAB: ${p.atributos.sabedoria}")
                            Text("CAR: ${p.atributos.carisma}")
                        }
                    }

                    HorizontalDivider(Modifier.padding(vertical = 16.dp))

                    Text("CARACTERÍSTICAS", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    Text("PV: ${p.pontosVida}")
                    Text("CA: ${p.classeArmadura}")
                    Text("Ataque: +${p.baseAtaqueTotal}")
                    Text("Movimento: ${p.raca.movimento}m")

                    if (!p.isValido()) {
                        HorizontalDivider(Modifier.padding(vertical = 16.dp))
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.errorContainer
                            )
                        ) {
                            Text(
                                "ATENÇÃO: Requisitos não atendidos!",
                                Modifier.padding(12.dp),
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Button(onClick = onSalvar, modifier = Modifier.fillMaxWidth()) {
                Text("Salvar Personagem")
            }

            Spacer(Modifier.height(8.dp))

            OutlinedButton(onClick = onReiniciar, modifier = Modifier.fillMaxWidth()) {
                Text("Criar Novo Personagem")
            }
        }
    }
}