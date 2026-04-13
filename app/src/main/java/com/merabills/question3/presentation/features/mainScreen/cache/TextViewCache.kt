package com.merabills.question3.presentation.features.mainScreen.cache

import android.content.Context
import android.util.TypedValue
import android.view.Gravity
import android.view.ViewGroup
import android.widget.TextView
import com.merabills.question3.presentation.utils.Cache
import com.merabills.question3.presentation.utils.dp

class TextViewCache(private val context: Context): Cache<TextView>() {
    override fun createInstance(): TextView {
        return TextView(context).apply {
            layoutParams = ViewGroup.LayoutParams(32.dp, 32.dp)
            gravity = Gravity.CENTER
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 10f)
        }
    }
}