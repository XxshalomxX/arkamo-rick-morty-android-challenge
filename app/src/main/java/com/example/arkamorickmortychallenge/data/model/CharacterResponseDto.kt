package com.example.arkamorickmortychallenge.data.model

import android.media.Image

data class CharacterResponseDto(
    val results: List<CharacterDto>
)

data class CharacterDto(
    val id: Int,
    val name: String,
    val status: String,
    val image: String,
)