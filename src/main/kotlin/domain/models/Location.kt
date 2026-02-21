package com.example.domain.models

import com.example.domain.enums.PlaceCategory

class Location(
    val name: String,
    val category: PlaceCategory,
    val rating: Double?,
    val description: String = "Опис ще не додано"
) {
    constructor(name: String, category: PlaceCategory) : this(name, category, rating = null)

    fun getShortInfo(category: PlaceCategory, name: String): String {
        return "$category: $name"
    }

    fun printDetails() {
        println("Назва: $name")
        println("Категорія: $category")
        println("Рейтинг: ${rating ?: 0}")
        println("Опис: $description")
    }

    companion object CreateSecretPlace {
        fun createSecretLocation(
            name: String,
            category: PlaceCategory,
            rating: Double?,
            description: String
        ): Location = Location(name, category, rating, description)
    }
}