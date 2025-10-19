package com.olddragon.app.domain.classe

import com.olddragon.app.domain.model.AtributosPersonagem

abstract class ClassePersonagem {
    abstract val nome: String
    abstract val dadoVida: String
    abstract val baseAtaque: Int
    abstract val atributoPrincipal: String
    abstract val armadursPermitidas: List<String>
    abstract val armasPermitidas: List<String>
    abstract val jogadasProtecao: Map<String, Int>

    abstract fun obterHabilidadesEspeciais(): List<String>
    abstract fun atendeRequisitos(atributos: AtributosPersonagem): Boolean

    fun calcularPontosVidaIniciais(modificadorConstituicao: Int): Int {
        val dadoBase = when (dadoVida) {
            "d4" -> 4
            "d6" -> 6
            "d8" -> 8
            "d10" -> 10
            "d12" -> 12
            else -> 6
        }
        return (dadoBase + modificadorConstituicao).coerceAtLeast(1)
    }
}

class Guerreiro : ClassePersonagem() {
    override val nome = "Guerreiro"
    override val dadoVida = "d8"
    override val baseAtaque = 1
    override val atributoPrincipal = "Força"
    override val armadursPermitidas = listOf("Todas")
    override val armasPermitidas = listOf("Todas")
    override val jogadasProtecao = mapOf(
        "Morte" to 12, "Varinhas" to 13, "Petrificação" to 14,
        "Sopro" to 15, "Magias" to 16
    )

    override fun obterHabilidadesEspeciais() = listOf(
        "Especialização Combate",
        "Todas armas/armaduras",
        "Múltiplos ataques nível 7+"
    )

    override fun atendeRequisitos(atributos: AtributosPersonagem) =
        atributos.forca.valor >= 9
}

class Clerigo : ClassePersonagem() {
    override val nome = "Clérigo"
    override val dadoVida = "d6"
    override val baseAtaque = 0
    override val atributoPrincipal = "Sabedoria"
    override val armadursPermitidas = listOf("Todas exceto placas")
    override val armasPermitidas = listOf("Armas de impacto")
    override val jogadasProtecao = mapOf(
        "Morte" to 11, "Varinhas" to 12, "Petrificação" to 14,
        "Sopro" to 16, "Magias" to 15
    )

    override fun obterHabilidadesEspeciais() = listOf(
        "Magias Divinas",
        "Expulsar Mortos-vivos",
        "Curar Imposição Mãos"
    )

    override fun atendeRequisitos(atributos: AtributosPersonagem) =
        atributos.sabedoria.valor >= 9
}

class Mago : ClassePersonagem() {
    override val nome = "Mago"
    override val dadoVida = "d4"
    override val baseAtaque = 0
    override val atributoPrincipal = "Inteligência"
    override val armadursPermitidas = listOf("Nenhuma")
    override val armasPermitidas = listOf("Adaga", "Bordão", "Dardo")
    override val jogadasProtecao = mapOf(
        "Morte" to 14, "Varinhas" to 11, "Petrificação" to 13,
        "Sopro" to 16, "Magias" to 12
    )

    override fun obterHabilidadesEspeciais() = listOf(
        "Magias Arcanas",
        "Pesquisa Mágica",
        "Identificar Itens Mágicos"
    )

    override fun atendeRequisitos(atributos: AtributosPersonagem) =
        atributos.inteligencia.valor >= 9
}

class Ladrao : ClassePersonagem() {
    override val nome = "Ladrão"
    override val dadoVida = "d4"
    override val baseAtaque = 0
    override val atributoPrincipal = "Destreza"
    override val armadursPermitidas = listOf("Couro", "Couro batido")
    override val armasPermitidas = listOf("Armas pequenas/médias")
    override val jogadasProtecao = mapOf(
        "Morte" to 13, "Varinhas" to 14, "Petrificação" to 12,
        "Sopro" to 16, "Magias" to 15
    )

    override fun obterHabilidadesEspeciais() = listOf(
        "Habilidades Ladrão",
        "Desarmar Armadilhas",
        "Ataque pelas Costas"
    )

    override fun atendeRequisitos(atributos: AtributosPersonagem) =
        atributos.destreza.valor >= 9
}