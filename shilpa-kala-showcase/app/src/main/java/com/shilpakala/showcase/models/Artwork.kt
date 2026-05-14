package com.shilpakala.showcase.models

data class Artwork(
    val id: Int,
    val title: String,
    val description: String,
    val artistName: String,
    val carvingStyle: String,
    val material: String,
    val dimensions: String,
    val price: String,
    val imageUrl: String,
    val isAvailable: Boolean = true
)
