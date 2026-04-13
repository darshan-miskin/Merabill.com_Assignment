package com.merabills.question3.presentation.features.mainScreen

import android.content.Context
import com.merabills.question3.presentation.features.mainScreen.adapters.BoxAdapter
import com.merabills.question3.presentation.features.mainScreen.adapters.BoxViewHolder
import com.merabills.question3.presentation.features.mainScreen.adapters.MainViewHolder
import com.merabills.question3.presentation.features.mainScreen.cache.BoxAdapterCache
import com.merabills.question3.presentation.features.mainScreen.cache.BoxViewHolderCache
import com.merabills.question3.presentation.features.mainScreen.cache.MainViewHolderCache
import com.merabills.question3.presentation.features.mainScreen.cache.RecyclerViewCache
import com.merabills.question3.presentation.features.mainScreen.cache.TextViewCache

class CacheManager(context: Context) {
    private val textViewCache = TextViewCache(context)
    private val boxViewHolderCache = BoxViewHolderCache(textViewCache)
    private val boxAdapterCache = BoxAdapterCache()
    private val recyclerViewCache = RecyclerViewCache(context)
    private val mainViewHolderCache = MainViewHolderCache(recyclerViewCache)

    fun boxAdapterCacheSize() = boxAdapterCache.size()
    fun boxViewHolderCacheSize() = boxViewHolderCache.size()
    fun rowViewHolderCacheSize() = mainViewHolderCache.size()

    fun acquireBoxAdapter(): BoxAdapter {
        return boxAdapterCache.acquireCache()
    }

    fun acquireBoxViewHolder(): BoxViewHolder {
        return boxViewHolderCache.acquireCache()
    }

    fun acquireRowViewHolder(): MainViewHolder {
        return mainViewHolderCache.acquireCache()
    }

    fun createRow(){
        recyclerViewCache.createCache()
        mainViewHolderCache.createCache()
    }

    fun createBox(){
        textViewCache.createCache()
        boxViewHolderCache.createCache()
    }

    fun createBoxAdapter(){
        boxAdapterCache.createCache()
    }
}