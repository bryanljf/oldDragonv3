package com.olddragon.app.domain.model

import com.olddragon.app.domain.classe.ClassePersonagem
import com.olddragon.app.domain.raca.Raca

data class Personagem(
    val nome: String,
    val raca: Raca,
    val classe: ClassePersonagem,
    val atributos: AtributosPersonagem
) {
    val pontosVida: Int = classe.calcularPontosVidaIniciais(atributos.constituicao.modificador)
    val classeArmadura: Int = 10 + atributos.destreza.modificador
    val baseAtaqueTotal: Int = classe.baseAtaque + when(classe.atributoPrincipal) {
        "Força" -> atributos.forca.modificador
        "Destreza" -> atributos.destreza.modificador
        else -> 0
    }

    fun isValido(): Boolean = classe.atendeRequisitos(atributos)
}