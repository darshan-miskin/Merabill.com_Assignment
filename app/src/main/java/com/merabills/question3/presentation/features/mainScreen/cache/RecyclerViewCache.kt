package com.merabills.question3.presentation.features.mainScreen.cache

import android.content.Context
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.merabills.question3.presentation.utils.Cache
import com.merabills.question3.presentation.utils.dp
import com.merabills.question3.presentation.utils.screenWidth

class RecyclerViewCache(private val context: Context): Cache<RecyclerView>() {
    override fun createInstance(): RecyclerView {
        return RecyclerView(context).apply {
            layoutParams = RecyclerView.LayoutParams(context.screenWidth(), 32.dp)
//            setRecycledViewPool(viewPool)
            setItemViewCacheSize(20)
            setHasFixedSize(true)
            isNestedScrollingEnabled = false
            layoutManager = LinearLayoutManager(context).also {
                it.orientation = LinearLayoutManager.HORIZONTAL
                it.initialPrefetchItemCount = 10
            }
        }
    }
}