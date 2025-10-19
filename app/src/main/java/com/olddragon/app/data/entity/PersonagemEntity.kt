package com.olddragon.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "personagens")
data class PersonagemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val nome: String,
    val racaNome: String,
    val classeNome: String,

    // Atributos
    val forca: Int,
    val destreza: Int,
    val constituicao: Int,
    val inteligencia: Int,
    val sabedoria: Int,
    val carisma: Int,

    // Características calculadas
    val pontosVida: Int,
    val classeArmadura: Int,
    val baseAtaque: Int,
    val movimento: Int,

    // Timestamp
    val dataCriacao: Long = System.currentTimeMillis()
)