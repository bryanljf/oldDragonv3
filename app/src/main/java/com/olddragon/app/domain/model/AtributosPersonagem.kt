package com.olddragon.app.domain.model

data class AtributosPersonagem(
    var forca: Atributo,
    var destreza: Atributo,
    var constituicao: Atributo,
    var inteligencia: Atributo,
    var sabedoria: Atributo,
    var carisma: Atributo
) {
    fun aplicarModificadoresRaciais(modificadores: Map<String, Int>) {
        modificadores.forEach { (atributo, modificador) ->
            when (atributo) {
                "forca" -> forca = Atributo((forca.valor + modificador).coerceIn(3, 18))
                "destreza" -> destreza = Atributo((destreza.valor + modificador).coerceIn(3, 18))
                "constituicao" -> constituicao = Atributo((constituicao.valor + modificador).coerceIn(3, 18))
                "inteligencia" -> inteligencia = Atributo((inteligencia.valor + modificador).coerceIn(3, 18))
                "sabedoria" -> sabedoria = Atributo((sabedoria.valor + modificador).coerceIn(3, 18))
                "carisma" -> carisma = Atributo((carisma.valor + modificador).coerceIn(3, 18))
            }
        }
    }
}