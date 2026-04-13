package com.merabills.question3.presentation.utils

import android.content.Context
import android.content.res.Resources
import android.os.Build
import android.view.View
import android.view.WindowManager

val Int.dp: Int
    get() = (this * Resources.getSystem().displayMetrics.density).toInt()

fun Context.screenWidth() =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        val wm = getSystemService(Context.WINDOW_SERVICE) as WindowManager
        wm.currentWindowMetrics.bounds.width()
    } else {
        resources.displayMetrics.widthPixels
    }

fun View.visible() { this.visibility = View.VISIBLE }
fun View.gone() { this.visibility = View.GONE }
fun View.invisible() { this.visibility = View.INVISIBLE }