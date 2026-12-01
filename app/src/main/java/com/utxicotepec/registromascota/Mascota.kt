package com.utxicotepec.registromascota

data class Mascota(
    val nombreMascota: String,
    val nombreDueno: String,
    val peso: Int,
    val fechaNacimiento: Long,
    val especie: String,
    val senasParticulares: String
)