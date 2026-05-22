package com.example.a6laba

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import kotlin.random.Random

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        // Задаем диапазон (можно изменить)
        val min = 0
        val max = 100

        // Генерируем случайное число
        val randomNumber = Random.nextInt(min, max + 1)

        // Обновляем текст в TextView
        val textViewRandom = findViewById<TextView>(R.id.textView_random)
        textViewRandom.text = randomNumber.toString()

        // Обновляем заголовок с диапазоном
        val textViewLabel = findViewById<TextView>(R.id.textView_label)
        textViewLabel.text = String.format(getString(R.string.random_label), max)
    }
}