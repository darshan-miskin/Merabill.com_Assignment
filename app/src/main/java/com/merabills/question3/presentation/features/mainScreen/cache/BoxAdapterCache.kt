package com.merabills.question3.presentation.features.mainScreen.cache

import com.merabills.question3.presentation.features.mainScreen.adapters.BoxAdapter
import com.merabills.question3.presentation.utils.Cache

class BoxAdapterCache: Cache<BoxAdapter>() {
    override fun createInstance(): BoxAdapter {
        return BoxAdapter()
    }
}