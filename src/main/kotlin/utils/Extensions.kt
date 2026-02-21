package com.example.utils

import com.example.domain.models.AudioGuide
import com.example.domain.models.Location

fun String.toHashTag(name: String): String {
    return "#$name"
}

fun Location.isHighlyRated(rating: Double): Boolean {
    return rating >= 4.5
}

fun AudioGuide.getFormattedDuration() : String {
    val hours = this.durationMinutes / 60
    val minutes = this.durationMinutes % 60

    return if (hours > 0) {
        "$hours год $minutes хв"
    } else {
        "$minutes хв"
    }
}