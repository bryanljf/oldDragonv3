package com.olddragon.app.domain.distribuicao

import com.olddragon.app.domain.model.Atributo
import com.olddragon.app.domain.model.AtributosPersonagem
import kotlin.random.Random

interface MetodoDistribuicao {
    fun gerarAtributos(): AtributosPersonagem
    val nome: String
    val descricao: String
}

class MetodoClassico : MetodoDistribuicao {
    override val nome = "Clássico"
    override val descricao = "3d6 na ordem fixa"

    override fun gerarAtributos() = AtributosPersonagem(
        forca = Atributo(rolar3d6()),
        destreza = Atributo(rolar3d6()),
        constituicao = Atributo(rolar3d6()),
        inteligencia = Atributo(rolar3d6()),
        sabedoria = Atributo(rolar3d6()),
        carisma = Atributo(rolar3d6())
    )

    private fun rolar3d6() = (1..3).sumOf { Random.nextInt(1, 7) }
}

class MetodoHeroico : MetodoDistribuicao {
    override val nome = "Heroico"
    override val descricao = "4d6 descartando menor"

    override fun gerarAtributos(): AtributosPersonagem {
        val valores = List(6) { rolar4d6() }.sortedDescending()
        return AtributosPersonagem(
            forca = Atributo(valores[3]),
            destreza = Atributo(valores[2]),
            constituicao = Atributo(valores[1]),
            inteligencia = Atributo(valores[0]),
            sabedoria = Atributo(valores[4]),
            carisma = Atributo(valores[5])
        )
    }

    private fun rolar4d6(): Int {
        val dados = (1..4).map { Random.nextInt(1, 7) }.sorted()
        return dados.drop(1).sum()
    }
}

class MetodoAventureiro : MetodoDistribuicao {
    override val nome = "Aventureiro"
    override val descricao = "3d6 seis vezes distribuível"

    override fun gerarAtributos(): AtributosPersonagem {
        val valores = List(6) { rolar3d6() }
        return AtributosPersonagem(
            forca = Atributo(valores[0]),
            destreza = Atributo(valores[1]),
            constituicao = Atributo(valores[2]),
            inteligencia = Atributo(valores[3]),
            sabedoria = Atributo(valores[4]),
            carisma = Atributo(valores[5])
        )
    }

    private fun rolar3d6() = (1..3).sumOf { Random.nextInt(1, 7) }
}