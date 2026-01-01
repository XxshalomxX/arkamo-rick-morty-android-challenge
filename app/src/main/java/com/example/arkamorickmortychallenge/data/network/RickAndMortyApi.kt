package com.example.arkamorickmortychallenge.data.network

import com.example.arkamorickmortychallenge.data.model.CharacterResponseDto
import retrofit2.http.GET

interface RickAndMortyApi {
    @GET("character")
    suspend fun getCharacters(): CharacterResponseDto
}