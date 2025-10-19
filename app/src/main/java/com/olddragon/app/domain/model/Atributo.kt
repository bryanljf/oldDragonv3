package com.olddragon.app.domain.model

data class Atributo(
    val valor: Int
) {
    val modificador: Int
        get() = when (valor) {
            in 3..8 -> -1
            in 9..12 -> 0
            in 13..15 -> 1
            in 16..17 -> 2
            18 -> 3
            else -> 0
        }

    override fun toString(): String = "$valor (${if (modificador >= 0) "+" else ""}$modificador)"
}