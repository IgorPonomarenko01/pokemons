package com.example.pokemontestbyponomarenkoigor.data.main

class PokResponse (
    override var resultCode: Int = 200,
    val results: List<PokEntity>
): Response()