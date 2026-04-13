package com.merabills.question3.presentation.features.mainScreen.adapters

import android.os.Parcelable
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.merabills.question3.presentation.features.mainScreen.ViewProvider
import com.merabills.question3.presentation.model.RowUi
import com.merabills.question3.presentation.utils.RowDiffUtil

class RowAdapter(
    val viewProvider: ViewProvider,
    val onClick: (rowId: Int, boxPos: Int, boxAdapter: BoxAdapter) -> Boolean
) : ListAdapter<RowUi, RowAdapter.MainViewHolder>(RowDiffUtil()) {
    private val viewPool = RecyclerView.RecycledViewPool().also {
        it.setMaxRecycledViews(BoxAdapter.ITEM_VIEW_TYPE_BOX, 200)
    }

    //Storing adapters in a map avoids constant memory allocation & de-allocation while vertical scrolling, reducing gc calls.
    val boxAdapterMap = HashMap<Int, BoxAdapter>()

    //saving scroll states for better user experience
    val scrollStates = HashMap<Int, Parcelable?>()

    init {
        setHasStableIds(true)
    }

    override fun getItemId(position: Int): Long {
        return getItem(position).id.toLong()
    }

    val boxClickListener: (rowId: Int, boxPos: Int) -> Unit = { rowId, boxPos -> //rowId & boxPos are correct everytime!
        // absoluteAdapterPosition is sometimes outdated and wrong after scroll

        val isRowDeleted = onClick.invoke(rowId, boxPos, boxAdapterMap.getValue(rowId))

        //free up memory of deleted row
        if (isRowDeleted) {
            boxAdapterMap.remove(rowId)
            scrollStates.remove(rowId)
        }
    }

    override fun onCreateViewHolder(group: ViewGroup, viewType: Int): MainViewHolder {
        return MainViewHolder(viewProvider.acquireRow().also { it.setRecycledViewPool(viewPool) })
    }

    override fun onBindViewHolder(holder: MainViewHolder, position: Int) {
        val row = getItem(position)

        val adapter = boxAdapterMap.getOrPut(row.id) {
            viewProvider.acquireBoxAdapter()
        }
        if (holder.recyclerView.adapter != adapter) {
            adapter.viewProvider = viewProvider
            adapter.rowId = row.id
            adapter.onClick = boxClickListener
            holder.recyclerView.adapter = adapter
        }
        adapter.submitList(row.list)

        val state = scrollStates[row.id]
        if (state != null) {
            holder.recyclerView.layoutManager?.onRestoreInstanceState(state)
        } else {
            holder.recyclerView.layoutManager?.scrollToPosition(0)
        }
    }

    inner class MainViewHolder(val recyclerView: RecyclerView) :
        RecyclerView.ViewHolder(recyclerView) {

        init {
            recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
                override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                    if (absoluteAdapterPosition < 0 ) return
                    val key = getItem(absoluteAdapterPosition).id
                    scrollStates[key] = recyclerView.layoutManager?.onSaveInstanceState()
                }
            })
        }
    }
}