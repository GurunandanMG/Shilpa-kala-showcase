package com.shilpakala.showcase.models

data class HeritageStyle(
    val id: Int,
    val name: String,
    val origin: String,
    val period: String,
    val description: String,
    val characteristics: List<String>,
    val imageUrl: String
)
