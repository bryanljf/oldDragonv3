package com.olddragon.app.data.repository

import com.olddragon.app.data.dao.PersonagemDao
import com.olddragon.app.data.entity.PersonagemEntity
import com.olddragon.app.domain.model.Personagem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PersonagemRepository(private val dao: PersonagemDao) {

    val allPersonagens: Flow<List<PersonagemEntity>> = dao.getAllPersonagens()

    suspend fun salvarPersonagem(personagem: Personagem): Long {
        val entity = personagemToEntity(personagem)
        return dao.insertPersonagem(entity)
    }

    suspend fun getPersonagemById(id: Long): PersonagemEntity? {
        return dao.getPersonagemById(id)
    }

    suspend fun deletePersonagem(personagem: PersonagemEntity) {
        dao.deletePersonagem(personagem)
    }

    suspend fun deletePersonagemById(id: Long) {
        dao.deletePersonagemById(id)
    }

    suspend fun getPersonagensCount(): Int {
        return dao.getPersonagensCount()
    }

    private fun personagemToEntity(personagem: Personagem): PersonagemEntity {
        return PersonagemEntity(
            nome = personagem.nome,
            racaNome = personagem.raca.nome,
            classeNome = personagem.classe.nome,
            forca = personagem.atributos.forca.valor,
            destreza = personagem.atributos.destreza.valor,
            constituicao = personagem.atributos.constituicao.valor,
            inteligencia = personagem.atributos.inteligencia.valor,
            sabedoria = personagem.atributos.sabedoria.valor,
            carisma = personagem.atributos.carisma.valor,
            pontosVida = personagem.pontosVida,
            classeArmadura = personagem.classeArmadura,
            baseAtaque = personagem.baseAtaqueTotal,
            movimento = personagem.raca.movimento
        )
    }
}