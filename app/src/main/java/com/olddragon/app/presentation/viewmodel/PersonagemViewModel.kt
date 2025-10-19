package com.olddragon.app.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.olddragon.app.data.database.AppDatabase
import com.olddragon.app.data.entity.PersonagemEntity
import com.olddragon.app.data.repository.PersonagemRepository
import com.olddragon.app.domain.classe.*
import com.olddragon.app.domain.distribuicao.*
import com.olddragon.app.domain.model.*
import com.olddragon.app.domain.raca.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class PersonagemState(
    val nome: String = "",
    val metodoSelecionado: Int = 0,
    val racaSelecionada: Int = 0,
    val classeSelecionada: Int = 0,
    val atributos: AtributosPersonagem? = null,
    val personagemCriado: Personagem? = null,
    val etapa: Int = 1,
    val personagensSalvos: List<PersonagemEntity> = emptyList(),
    val mensagemSucesso: String? = null
)

class PersonagemViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: PersonagemRepository
    private val _state = MutableStateFlow(PersonagemState())
    val state: StateFlow<PersonagemState> = _state.asStateFlow()

    private val metodos = listOf(MetodoClassico(), MetodoHeroico(), MetodoAventureiro())
    private val racas = listOf(Humano(), Elfo(), Anao(), Halfling())
    private val classes = listOf(Guerreiro(), Clerigo(), Mago(), Ladrao())

    init {
        val dao = AppDatabase.getDatabase(application).personagemDao()
        repository = PersonagemRepository(dao)

        viewModelScope.launch {
            repository.allPersonagens.collect { personagens ->
                _state.update { it.copy(personagensSalvos = personagens) }
            }
        }
    }

    fun setNome(nome: String) {
        _state.update { it.copy(nome = nome) }
    }

    fun setMetodo(indice: Int) {
        _state.update { it.copy(metodoSelecionado = indice) }
    }

    fun setRaca(indice: Int) {
        _state.update { it.copy(racaSelecionada = indice) }
    }

    fun setClasse(indice: Int) {
        _state.update { it.copy(classeSelecionada = indice) }
    }

    fun gerarAtributos() {
        val metodo = metodos[_state.value.metodoSelecionado]
        val atributos = metodo.gerarAtributos()
        _state.update { it.copy(atributos = atributos) }
    }

    fun criarPersonagem() {
        val state = _state.value
        val atributos = state.atributos ?: return

        val racaSelecionada = racas[state.racaSelecionada]
        racaSelecionada.aplicarModificadores(atributos)

        val personagem = Personagem(
            nome = state.nome.ifEmpty { "Aventureiro" },
            raca = racaSelecionada,
            classe = classes[state.classeSelecionada],
            atributos = atributos
        )

        _state.update { it.copy(personagemCriado = personagem, etapa = 5) }
    }

    fun salvarPersonagem() {
        val personagem = _state.value.personagemCriado ?: return

        viewModelScope.launch {
            try {
                repository.salvarPersonagem(personagem)
                _state.update {
                    it.copy(mensagemSucesso = "Personagem salvo com sucesso!")
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(mensagemSucesso = "Erro ao salvar: ${e.message}")
                }
            }
        }
    }

    fun deletarPersonagem(personagem: PersonagemEntity) {
        viewModelScope.launch {
            try {
                repository.deletePersonagem(personagem)
                _state.update {
                    it.copy(mensagemSucesso = "Personagem excluído!")
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(mensagemSucesso = "Erro ao excluir: ${e.message}")
                }
            }
        }
    }

    fun limparMensagem() {
        _state.update { it.copy(mensagemSucesso = null) }
    }

    fun proximaEtapa() {
        if (_state.value.etapa < 5) {
            _state.update { it.copy(etapa = it.etapa + 1) }
        }
    }

    fun etapaAnterior() {
        if (_state.value.etapa > 1) {
            _state.update { it.copy(etapa = it.etapa - 1) }
        }
    }

    fun reiniciar() {
        _state.update {
            it.copy(
                nome = "",
                metodoSelecionado = 0,
                racaSelecionada = 0,
                classeSelecionada = 0,
                atributos = null,
                personagemCriado = null,
                etapa = 1
            )
        }
    }

    fun getMetodos() = metodos
    fun getRacas() = racas
    fun getClasses() = classes
}