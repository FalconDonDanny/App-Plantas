package com.example.plantacare

import java.io.Serializable

data class Planta(
    val id: String = "",
    val nombre: String = "",
    val especie: String = "",
    var riegos: Int = 0
) : Serializable
