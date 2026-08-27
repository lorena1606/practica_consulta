package com.example.practica_consulta.domain.repository

import com.example.practica_consulta.domain.model.Character

interface CharacterRepository {
    suspend fun getCharactersByName(
        name: String
    ): List<Character>
}