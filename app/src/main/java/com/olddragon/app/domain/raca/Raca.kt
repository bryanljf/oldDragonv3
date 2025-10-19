package com.olddragon.app.domain.raca

import com.olddragon.app.domain.model.AtributosPersonagem

abstract class Raca {
    abstract val nome: String
    abstract val movimento: Int
    abstract val infravisao: Int
    abstract val alinhamentos: List<String>
    abstract val modificadoresAtributos: Map<String, Int>

    abstract fun obterHabilidadesEspeciais(): List<String>

    fun aplicarModificadores(atributos: AtributosPersonagem): AtributosPersonagem {
        atributos.aplicarModificadoresRaciais(modificadoresAtributos)
        return atributos
    }
}

class Humano : Raca() {
    override val nome = "Humano"
    override val movimento = 9
    override val infravisao = 0
    override val alinhamentos = listOf("Ordem", "Neutralidade", "Caos")
    override val modificadoresAtributos = emptyMap<String, Int>()

    override fun obterHabilidadesEspeciais() = listOf(
        "Aprendizado: +10% XP",
        "Adaptabilidade: +1 JP",
        "Versátil: +1/-1 atributo"
    )
}

class Elfo : Raca() {
    override val nome = "Elfo"
    override val movimento = 9
    override val infravisao = 18
    override val alinhamentos = listOf("Ordem", "Caos")
    override val modificadoresAtributos = mapOf("destreza" to 1, "constituicao" to -1)

    override fun obterHabilidadesEspeciais() = listOf(
        "Detecção Portas Secretas",
        "Resistência Magia +2",
        "Afinidade Arcos +1"
    )
}

class Anao : Raca() {
    override val nome = "Anão"
    override val movimento = 6
    override val infravisao = 18
    override val alinhamentos = listOf("Ordem", "Neutralidade")
    override val modificadoresAtributos = mapOf("constituicao" to 1, "carisma" to -1)

    override fun obterHabilidadesEspeciais() = listOf(
        "Detecção Pedra",
        "Resistência Magia +4",
        "Resistência Venenos +4"
    )
}

class Halfling : Raca() {
    override val nome = "Halfling"
    override val movimento = 6
    override val infravisao = 0
    override val alinhamentos = listOf("Ordem", "Neutralidade")
    override val modificadoresAtributos = mapOf("destreza" to 1, "forca" to -1)

    override fun obterHabilidadesEspeciais() = listOf(
        "Furtividade Natural",
        "Precisão Projéteis +1",
        "Resistência Magia +4"
    )
}