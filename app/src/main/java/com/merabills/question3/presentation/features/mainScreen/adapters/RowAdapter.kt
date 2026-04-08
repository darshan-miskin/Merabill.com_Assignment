package com.merabills.question3.presentation.features.mainScreen.adapters

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.merabills.question3.presentation.model.RowUi
import com.merabills.question3.presentation.utils.RowDiffUtil
import com.merabills.question3.databinding.LayoutRecyclerRowBinding
import com.merabills.question3.presentation.model.BoxUi

class RowAdapter(val onClick: (rowPos: Int, boxPos: Int, boxAdapter: BoxAdapter) -> Boolean) :
    ListAdapter<RowUi, RowAdapter.MainViewHolder>(RowDiffUtil()) {
    private val viewPool = RecyclerView.RecycledViewPool().also {
        it.setMaxRecycledViews(1, 10000)
    }

    private val boxAdapterMap = HashMap<Int, BoxAdapter>()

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
        binding.rvRow.setItemViewCacheSize(100)
        binding.rvRow.layoutManager = LinearLayoutManager(group.context).also {
            it.orientation = LinearLayoutManager.HORIZONTAL
            it.initialPrefetchItemCount = 20
        }
        return MainViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MainViewHolder, position: Int) {
        val row = getItem(position)
        if(boxAdapterMap[row.id] == null) {
            val adapter = BoxAdapter(row.id, holder.boxClickListener)
            holder.binding.rvRow.adapter = adapter
            boxAdapterMap[row.id] = adapter
        }else
            holder.binding.rvRow.adapter = boxAdapterMap[row.id]

        boxAdapterMap.getValue(row.id).submitList(ArrayList(row.list))
    }

    inner class MainViewHolder(val binding: LayoutRecyclerRowBinding) :
        RecyclerView.ViewHolder(binding.root) {
        val boxClickListener: (rowPos: Int, boxPos: Int) -> Unit = listener@{ rowPos, boxPos -> //rowPos & boxPos are correct everytime!
            // absoluteAdapterPosition is sometimes outdated and wrong after scroll
            // currentList[rowPos].list[boxPos].id} gives incorrect data i.e currentList is sometimes outdated

            val isRowDeleted = onClick.invoke(rowPos, boxPos, boxAdapterMap.getValue(rowPos))

//            if (isRowDeleted)
//                boxAdapterMap.remove(rowPos)
        }
    }
}