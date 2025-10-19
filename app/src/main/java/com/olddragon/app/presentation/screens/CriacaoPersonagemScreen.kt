package com.olddragon.app.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.olddragon.app.presentation.viewmodel.PersonagemViewModel
import com.olddragon.app.presentation.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CriacaoPersonagemScreen(viewModel: PersonagemViewModel) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Old Dragon - Criação") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            Column(
                Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(16.dp))
                EtapaIndicator(state.etapa)
                Spacer(Modifier.height(24.dp))

                when (state.etapa) {
                    1 -> EtapaNome(
                        nome = state.nome,
                        onNomeChange = viewModel::setNome,
                        onProximo = viewModel::proximaEtapa
                    )
                    2 -> EtapaMetodo(
                        metodoSelecionado = state.metodoSelecionado,
                        onMetodoSelect = viewModel::setMetodo,
                        onProximo = {
                            viewModel.gerarAtributos()
                            viewModel.proximaEtapa()
                        },
                        onVoltar = viewModel::etapaAnterior
                    )
                    3 -> EtapaRaca(
                        racaSelecionada = state.racaSelecionada,
                        racas = viewModel.getRacas(),
                        atributos = state.atributos,
                        onRacaSelect = viewModel::setRaca,
                        onProximo = viewModel::proximaEtapa,
                        onVoltar = viewModel::etapaAnterior
                    )
                    4 -> EtapaClasse(
                        classeSelecionada = state.classeSelecionada,
                        classes = viewModel.getClasses(),
                        onClasseSelect = viewModel::setClasse,
                        onCriar = viewModel::criarPersonagem,
                        onVoltar = viewModel::etapaAnterior
                    )
                    5 -> EtapaFicha(
                        personagem = state.personagemCriado,
                        onSalvar = viewModel::salvarPersonagem,
                        onReiniciar = viewModel::reiniciar
                    )
                }
            }

            state.mensagemSucesso?.let { mensagem ->
                Snackbar(
                    modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp),
                    action = {
                        TextButton(onClick = viewModel::limparMensagem) {
                            Text("OK")
                        }
                    }
                ) {
                    Text(mensagem)
                }
            }
        }
    }
}