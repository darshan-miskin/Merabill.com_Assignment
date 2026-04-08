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

class RowAdapter(val onClick: (rowPos: Int, boxPos: Int, boxAdapter: BoxAdapter) -> Unit) :
    ListAdapter<RowUi, RowAdapter.MainViewHolder>(RowDiffUtil()) {
    private val viewPool = RecyclerView.RecycledViewPool().also {
        it.setMaxRecycledViews(1, 10000)
    }

//    init {
//        setHasStableIds(true)
//    }
//
//    override fun getItemId(position: Int): Long {
//        return getItem(position).id.toLong()
//    }

    override fun onCreateViewHolder(group: ViewGroup, viewType: Int): MainViewHolder {
        val binding =
            LayoutRecyclerRowBinding.inflate(LayoutInflater.from(group.context), group, false)
        binding.rvRow.setRecycledViewPool(viewPool)
        binding.rvRow.layoutManager = LinearLayoutManager(group.context).also {
            it.orientation = LinearLayoutManager.HORIZONTAL
            it.initialPrefetchItemCount = 100
        }
        return MainViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MainViewHolder, position: Int) {
        val row = getItem(position)
        val adapter = BoxAdapter(row.id, holder.boxClickListener)
        holder.binding.rvRow.adapter = adapter
        adapter.submitList(row.list)
    }

    inner class MainViewHolder(val binding: LayoutRecyclerRowBinding) :
        RecyclerView.ViewHolder(binding.root) {
        val boxClickListener: (rowPos: Int, boxPos: Int, adapter: BoxAdapter) -> Unit = listener@{ rowPos, boxPos, adapter -> //rowPos & boxPos are correct everytime!
            //absoluteAdapterPosition and holder.row are sometimes outdated and wrong after scroll

            val boxList = ArrayList(adapter.currentList)
            Log.d("asdf RowAdapter","boxAdapter.holder.rowId: $rowPos")
            Log.d("asdf RowAdapter","deletingBox: ${boxList[boxPos].id}")

            boxList.removeAt(boxPos)
            adapter.submitList(boxList)

            onClick.invoke(rowPos, boxPos, adapter)

//            if (currentList[rowPos].list.isEmpty()) {
//                val newList = ArrayList(currentList)
//                newList.removeAt(rowPos)
//                submitList(newList)
//            }

        }
    }
}