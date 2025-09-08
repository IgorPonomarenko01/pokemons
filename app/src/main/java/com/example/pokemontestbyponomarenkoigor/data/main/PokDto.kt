package com.example.pokemontestbyponomarenkoigor.data.main

data class PokDto(
    val id: Int,
    val name: String,
    val stats: List<StatDto>,
    val types: List<TypeDto>,
    val sprites: SpriteDto
)

data class StatDto(
    val stat: StatInfoDto,
    val base_stat: Int
)

data class StatInfoDto(
    val name: String
)

data class TypeDto(
    val type: TypeInfoDto
)

data class TypeInfoDto(
    val name: String
)

data class SpriteDto(
    val front_default: String,
    val other: OtherSpritesDto? = null
)

data class OtherSpritesDto(
    val official_artwork: OfficialArtworkDto? = null
)

data class OfficialArtworkDto(
    val front_default: String
)