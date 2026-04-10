package com.merabills.question3.presentation.features.mainScreen.adapters

import android.os.Parcelable
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.merabills.question3.presentation.model.RowUi
import com.merabills.question3.presentation.utils.RowDiffUtil
import com.merabills.question3.databinding.LayoutRecyclerRowBinding

class RowAdapter(val onClick: (rowId: Int, boxPos: Int, boxAdapter: BoxAdapter) -> Boolean) :
    ListAdapter<RowUi, RowAdapter.MainViewHolder>(RowDiffUtil()) {
    private val viewPool = RecyclerView.RecycledViewPool().also {
        it.setMaxRecycledViews(BoxAdapter.ITEM_VIEW_TYPE_BOX, 60)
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

    override fun onCreateViewHolder(group: ViewGroup, viewType: Int): MainViewHolder {
        val binding =
            LayoutRecyclerRowBinding.inflate(LayoutInflater.from(group.context), group, false)
        binding.rvRow.setRecycledViewPool(viewPool)
        binding.rvRow.setItemViewCacheSize(5)
        binding.rvRow.setHasFixedSize(true)
        binding.rvRow.isNestedScrollingEnabled = false
        binding.rvRow.layoutManager = LinearLayoutManager(group.context).also {
            it.orientation = LinearLayoutManager.HORIZONTAL
            it.initialPrefetchItemCount = 6
        }
        return MainViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MainViewHolder, position: Int) {
        val row = getItem(position)
        if (boxAdapterMap[row.id] == null) {
            val adapter = BoxAdapter(row.id, holder.boxClickListener)
            holder.binding.rvRow.adapter = adapter
            boxAdapterMap[row.id] = adapter
        } else
            holder.binding.rvRow.adapter = boxAdapterMap[row.id]
        boxAdapterMap.getValue(row.id).submitList(row.list)

        val state = scrollStates[row.id]
        if (state != null) {
            holder.binding.rvRow.layoutManager?.onRestoreInstanceState(state)
        } else {
            holder.binding.rvRow.layoutManager?.scrollToPosition(0)
        }
    }

    inner class MainViewHolder(val binding: LayoutRecyclerRowBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.rvRow.addOnScrollListener(object : RecyclerView.OnScrollListener() {
                override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                    val key = getItem(absoluteAdapterPosition).id
                    scrollStates[key] = binding.rvRow.layoutManager?.onSaveInstanceState()
                }
            })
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
    }
}