package com.merabills.question3.presentation.features.mainScreen.cache

import com.merabills.question3.presentation.features.mainScreen.adapters.MainViewHolder
import com.merabills.question3.presentation.utils.Cache

class MainViewHolderCache(private val recyclerViewCache: RecyclerViewCache): Cache<MainViewHolder>() {
    override fun createInstance(): MainViewHolder {
        return MainViewHolder(recyclerViewCache.acquireCache())
    }
}