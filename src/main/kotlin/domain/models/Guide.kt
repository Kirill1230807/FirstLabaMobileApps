package com.example.domain.models

open class Guide(val title: String, val author: String, val basePrice: Double) {
    open fun startGuide() {
        println("Розпочинаємо гід: $title від автора: $author. Вартість: $basePrice")
    }
}

class AudioGuide(
    title: String,
    author: String,
    basePrice: Double,
    val durationMinutes: Int,
    val narratorVoice: String
) :
    Guide(title = title, author = author, basePrice = basePrice) {

    fun play() {
        println("Відтворення аудіогіда: $title з початку. Тривалість: $durationMinutes")
    }

    fun play(startMinutes: Int) {
        if (startMinutes in 0..durationMinutes) {
            println("Відтворення аудіогіда: $title з $durationMinutes-ї хвилини.")
        } else {
            println("Помилка: Невірна хвилина для старту")
        }
    }
}