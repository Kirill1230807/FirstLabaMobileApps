package com.example.data

import com.example.domain.models.Location

object RouteManager {
    private val currentRoute = mutableListOf<Location>()

    fun addLocation(loc: Location) {
        currentRoute.add(loc)
        println("Додано локацію до маршруту: $loc")
    }

    fun clearRoute() {
        currentRoute.clear()
        println("Маршрут повністю очищено")
    }

    fun printRoute() {
        if (currentRoute.isEmpty()) {
            println("Маршрут наразі порожній.")
            return
        }
        println("Ваш поточний маршрут:")
        currentRoute.forEachIndexed { index, location ->
            println("  ${index + 1}. ${location.name}")
        }
    }

    fun printFilteredRoute(predicate: (Location) -> Boolean) {
        println("Відфільтровані локації:")

        val filteredList = currentRoute.filter(predicate)

        if (filteredList.isEmpty()) {
            println("Нічого не знайдено за цим критерієм.")
        } else {
            filteredList.forEach { loc ->
                val ratingStr = loc.rating?.toString() ?: "Немає оцінки"
                println("  - ${loc.name} (Рейтинг: $ratingStr)")
            }
        }
    }
}