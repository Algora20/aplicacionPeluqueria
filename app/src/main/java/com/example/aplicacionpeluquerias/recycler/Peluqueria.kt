package com.example.aplicacionpeluquerias.recycler

data class Peluqueria (
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val imagenResId: Int,
    val fav: Boolean = false
)