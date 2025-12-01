package com.example.ej2_tema4_pmdm

import androidx.annotation.DrawableRes

data class Tienda(
    val nombre: String,
    val calle: String,
    val productoPrincipal: String,
    val latitud: Double,
    val longitud: Double,
    val descripcion: String,
    val oferta: Boolean,
    @DrawableRes var photo: Int
)
