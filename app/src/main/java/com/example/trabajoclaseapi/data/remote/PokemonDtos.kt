package com.example.trabajoclaseapi.data.remote

data class PokemonListResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<PokemonDto>
)

data class PokemonDto(
    val name: String,
    val url: String
) {
    val id: Int
        get() = url.trimEnd('/').split('/').last().toIntOrNull() ?: 0
}

data class PokemonResumen(
    val id: Int,
    val nombre: String
)

fun PokemonDto.aResumen() = PokemonResumen(
    id = id,
    nombre = name
)
