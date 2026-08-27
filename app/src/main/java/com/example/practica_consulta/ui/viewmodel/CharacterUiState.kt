package com.example.practica_consulta.ui.viewmodel

import com.example.practica_consulta.domain.model.Character

data class CharacterUiState(
    val isLoading: Boolean = false,
    val characters: List<Character> = emptyList(),
    val errorMessage: String? = null
)