package com.example.p1


import kotlinx.serialization.Serializable

// Usamos 'data object' para pantallas que NO reciben datos
@Serializable
data object HomeRoute

@Serializable
data object ProfileRoute

// Usamos 'data class' para pantallas que SÍ reciben datos (parámetros)
@Serializable
data class DetailRoute(
    val itemId: String,
    val title: String = "Sin Título"
)