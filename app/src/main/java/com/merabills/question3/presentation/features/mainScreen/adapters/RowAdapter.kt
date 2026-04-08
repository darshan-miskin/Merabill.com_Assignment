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

class RowAdapter(val onClick: (rowId: Int, boxId: Int) -> Unit) :
    ListAdapter<RowUi, RowAdapter.MainViewHolder>(RowDiffUtil()) {
    private val viewPool = RecyclerView.RecycledViewPool()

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
        viewPool.setMaxRecycledViews(viewType, 10000)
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
        val boxClickListener: (rowPos: Int, boxPos: Int) -> Unit = listener@{ rowPos, boxPos -> //rowPos & boxPos are correct everytime!
            //absoluteAdapterPosition and holder.row are sometimes outdated and wrong after scroll
            Log.d("asdf RowAdapter","boxAdapter.holder.rowId: $rowPos")
            val boxList = currentList[rowPos].list

            Log.d("asdf RowAdapter","deletingBox: ${boxList[boxPos].id}")
//            boxList.removeAt(boxPos)

//            adapter.submitList(ArrayList(boxList))

//            if (currentList[rowPos].list.isEmpty()) {
//                val newList = ArrayList(currentList)
//                newList.removeAt(rowPos)
//                submitList(newList)
//            }

        }
    }
}