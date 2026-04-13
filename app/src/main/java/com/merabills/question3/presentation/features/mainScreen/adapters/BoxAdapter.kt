package com.merabills.question3.presentation.features.mainScreen.adapters

import android.util.Log
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.merabills.question3.presentation.features.mainScreen.CacheManager
import com.merabills.question3.presentation.model.BoxUi
import com.merabills.question3.presentation.utils.BoxDiffUtil

class BoxAdapter : ListAdapter<BoxUi, BoxViewHolder>(BoxDiffUtil()) {

    companion object {
        const val ITEM_VIEW_TYPE_BOX = 101
        var counter = 1L
    }

    lateinit var cacheManager: CacheManager
    var rowId: Int = -1
    lateinit var onClick: (rowId: Int, boxPos: Int) -> Unit

    init {
        setHasStableIds(true)
    }

    override fun getItemId(position: Int): Long {
        return getItem(position).id.toLong()
    }

    override fun getItemViewType(position: Int): Int {
        return ITEM_VIEW_TYPE_BOX
    }

    override fun onCreateViewHolder(group: ViewGroup, viewType: Int): BoxViewHolder {
        val holder = cacheManager.acquireBoxViewHolder()
        holder.onClick = onClick
//        Log.d("asdfBoxOnCreate", "cacheBoxViewHolderSize: ${cacheManager.boxViewHolderCacheSize()}")
        return holder
    }

    override fun onBindViewHolder(holder: BoxViewHolder, position: Int) {
        val item = getItem(position)
        holder.rowId = rowId  //required to get correct row
        holder.textView.text = item.id.toString()
        holder.textView.setBackgroundColor(item.color)
    }

}


class BoxViewHolder(val textView: TextView) :
    RecyclerView.ViewHolder(textView) {
    var rowId = -1

    lateinit var onClick: (rowId: Int, boxPos: Int) -> Unit

    init {
        textView.setOnClickListener {
            if (absoluteAdapterPosition < 0) return@setOnClickListener //added safety when clicking fast
            onClick.invoke(rowId, absoluteAdapterPosition)
        }
    }
}