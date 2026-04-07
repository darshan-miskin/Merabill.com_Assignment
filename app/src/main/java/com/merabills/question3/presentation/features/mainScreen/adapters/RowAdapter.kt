package com.merabills.question3.presentation.features.mainScreen.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.merabills.question3.presentation.model.RowUi
import com.merabills.question3.presentation.utils.RowDiffUtil
import com.merabills.question3.databinding.LayoutRecyclerRowBinding

class RowAdapter: ListAdapter<RowUi, RowAdapter.MainViewHolder>(RowDiffUtil()) {

    override fun onCreateViewHolder(group: ViewGroup, viewType: Int): MainViewHolder {
        val binding = LayoutRecyclerRowBinding.inflate(LayoutInflater.from(group.context), group, false)
        return MainViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MainViewHolder, position: Int) {
        holder.binding.rvRow.adapter = holder.adapter
        holder.adapter.submitList(getItem(position).list)
    }

    inner class MainViewHolder(val binding: LayoutRecyclerRowBinding): RecyclerView.ViewHolder(binding.root){
        val adapter = BoxAdapter()
    }
}