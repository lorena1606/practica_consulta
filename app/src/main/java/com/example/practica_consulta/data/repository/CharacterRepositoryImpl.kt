package com.example.practica_consulta.data.repository

import com.example.practica_consulta.data.mapper.toDomain
import com.example.practica_consulta.data.remote.api.CharacterApiService
import com.example.practica_consulta.domain.model.Character
import com.example.practica_consulta.domain.repository.CharacterRepository
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: CharacterApiService
) : CharacterRepository {
    override suspend fun getCharactersByName(
        name: String
    ): List<Character> {
        val response = api.getCharactersByName(name)
        return response.results.map { characterDto ->
            characterDto.toDomain()
        }
    }
}