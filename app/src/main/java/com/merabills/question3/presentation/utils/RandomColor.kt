package com.merabills.question3.presentation.utils

import android.graphics.Color
import kotlin.random.Random

fun getRandomColor(): Int {
    val red = Random.nextInt(256)
    val green = Random.nextInt(256)
    val blue = Random.nextInt(256)

    return Color.rgb(red, green, blue)
}