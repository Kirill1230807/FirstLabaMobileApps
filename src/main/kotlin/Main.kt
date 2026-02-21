package com.example

import com.example.data.RouteManager
import com.example.domain.enums.PlaceCategory
import com.example.domain.models.AudioGuide
import com.example.domain.models.Guide
import com.example.domain.models.Location
import com.example.utils.getFormattedDuration
import com.example.utils.isHighlyRated
import com.example.utils.toHashTag

fun main() {

    val cafe = Location("Затишна Кав'ярня", PlaceCategory.RESTAURANT)

    val museum =
        Location("Музей мистецтв", PlaceCategory.MUSEUM, rating = 4.8, description = "Головний музей міста")
    val park = Location("Старий Парк", PlaceCategory.PARK, rating = 4.0)

    val secretPlace =
        Location.createSecretLocation("Підземелля", PlaceCategory.HISTORICAL_SITE, 4.9, "Таємні ходи під містом")

    println("1. Інформація про локації")
    println(cafe.getShortInfo(cafe.category, cafe.name))
    museum.printDetails()
    println()

    println("2. Робота з гідами (Наслідування та Перевантаження)")
    val baseGuide = Guide("Оглядова екскурсія", "Іван", 200.0)
    val audioGuide = AudioGuide("Таємниці міста", "Олена", 150.0, 95, "Жіночий")

    baseGuide.startGuide()
    audioGuide.startGuide()

    println("\nПеревантаження методів:")
    audioGuide.play()
    audioGuide.play(startMinutes = 15)
    println()

    println("3. Використання Extensions (Розширень)")
    val myTrip = "Подорож"
    println("Згенерований хештег: " + myTrip.toHashTag("Київ"))

    println("Форматований час аудіогіда: ${audioGuide.getFormattedDuration()}")
    println("Чи високо оцінений музей? - ${museum.isHighlyRated(museum.rating ?: 0.0)}")
    println()

    println("4. Управління маршрутом (Singleton)")
    RouteManager.addLocation(cafe)
    RouteManager.addLocation(museum)
    RouteManager.addLocation(park)
    RouteManager.addLocation(secretPlace)

    println("\nПовний маршрут:")
    RouteManager.printRoute()

    println("\n5. Фільтрація маршруту (Lambda + Nullable)")
    val filterBestPlaces = { loc: Location -> (loc.rating ?: 0.0) >= 4.5 }
    RouteManager.printFilteredRoute(filterBestPlaces)

    println("\nОчищення:")
    RouteManager.clearRoute()
}