package com.merabills.question3.presentation.features.mainScreen.cache

import com.merabills.question3.presentation.features.mainScreen.adapters.BoxViewHolder
import com.merabills.question3.presentation.utils.Cache

class BoxViewHolderCache(private val textViewCache: TextViewCache): Cache<BoxViewHolder>() {
    override fun createInstance(): BoxViewHolder {
        return BoxViewHolder(textViewCache.acquireCache())
    }
}