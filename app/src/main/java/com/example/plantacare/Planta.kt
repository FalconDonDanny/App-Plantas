package com.example.plantacare

import java.io.Serializable

data class Planta(
    val nombre: String,
    val descripcion: String,
    val ubicacion: String,
    var riegosRealizados: Int
) : Serializable
