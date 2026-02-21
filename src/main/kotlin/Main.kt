package com.example

import com.example.data.RouteManager
import com.example.domain.enums.PlaceCategory
import com.example.domain.models.Location

fun main() {
    val museum = Location("Музей мистецтв", PlaceCategory.MUSEUM, rating = 4.8)
    val park = Location("Старий Парк", PlaceCategory.PARK, rating = 4.0)
    val cafe = Location("Кав'ярня", PlaceCategory.RESTAURANT, rating = null)

    RouteManager.addLocation(museum)
    RouteManager.addLocation(park)
    RouteManager.addLocation(cafe)

    val filterBestPlaces = { loc: Location -> (loc.rating ?: 0.0) >= 4.5 }

    RouteManager.printFilteredRoute(filterBestPlaces)
}