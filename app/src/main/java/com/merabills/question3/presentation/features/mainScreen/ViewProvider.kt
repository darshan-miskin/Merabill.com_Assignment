package com.merabills.question3.presentation.features.mainScreen

import android.content.Context
import android.util.TypedValue
import android.view.Gravity
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.merabills.question3.presentation.features.mainScreen.adapters.BoxAdapter
import com.merabills.question3.presentation.utils.dp
import com.merabills.question3.presentation.utils.screenWidth
import java.util.Stack

class ViewProvider(val context: Context) {
    private val prebuiltRows = Stack<RecyclerView>()

    private val prebuiltBoxes = Stack<TextView>()
    private val prebuiltBoxAdapters = Stack<BoxAdapter>()

    fun rowSize() = prebuiltRows.size
    fun boxSize() = prebuiltBoxes.size

    fun boxAdapterSize() = prebuiltBoxAdapters.size

    fun createRow() {
        val rv = createRowInstance()
        prebuiltRows.push(rv)
    }

    fun createBox() {
        val tv = createBoxInstance()
        prebuiltBoxes.push(tv)
    }

    fun createBoxAdapter() {
        val a = createBoxAdapterInstance()
        prebuiltBoxAdapters.push(a)
    }

    private fun createRowInstance(): RecyclerView {
        return RecyclerView(context).apply {
            layoutParams = RecyclerView.LayoutParams(context.screenWidth(), 32.dp)
//            setRecycledViewPool(viewPool)
            setItemViewCacheSize(5)
            setHasFixedSize(true)
            isNestedScrollingEnabled = false
            layoutManager = LinearLayoutManager(context).also {
                it.orientation = LinearLayoutManager.HORIZONTAL
//                it.initialPrefetchItemCount = 14
            }
        }
    }

    private fun createBoxInstance(): TextView {
        return TextView(context).apply {
            layoutParams = ViewGroup.LayoutParams(32.dp, 32.dp)
            gravity = Gravity.CENTER
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 10f)
        }
    }

    private fun createBoxAdapterInstance(): BoxAdapter {
        return BoxAdapter()
    }

    fun acquireRow(): RecyclerView {
        return if (prebuiltRows.isNotEmpty()) prebuiltRows.pop() else createRowInstance()
    }

    fun acquireBox(): TextView {
        return if (prebuiltBoxes.isNotEmpty()) prebuiltBoxes.pop() else createBoxInstance()
    }

    fun acquireBoxAdapter(): BoxAdapter {
        return if (prebuiltBoxAdapters.isNotEmpty()) prebuiltBoxAdapters.pop() else createBoxAdapterInstance()
    }
}