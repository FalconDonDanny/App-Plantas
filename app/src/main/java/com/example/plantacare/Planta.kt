package com.example.plantacare

import java.io.Serializable

data class Planta(
    val nombre: String,
    val especie: String,
    var riegos: Int
) : Serializable
