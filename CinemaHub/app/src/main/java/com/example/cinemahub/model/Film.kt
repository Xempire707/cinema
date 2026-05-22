package com.example.cinemahub.model

import java.io.Serializable

data class Film(
    val id: Int,
    val titolo: String,
    val genere: String,
    val durata: String,
    val voto: Double,
    val descrizione: String,
    val orari: List<String>,
    val immagineRes: Int  // R.drawable.xxx
) : Serializable
