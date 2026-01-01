package com.example.arkamorickmortychallenge.data.repository

import com.example.arkamorickmortychallenge.data.model.CharacterDto
import com.example.arkamorickmortychallenge.data.network.RickAndMortyApi

class CharactersRepository(
    private val api: RickAndMortyApi
) {
    suspend fun fetchCharacters(): List<CharacterDto> {
        return api.getCharacters().results
    }
}