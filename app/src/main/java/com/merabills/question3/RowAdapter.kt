package com.merabills.question3

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.merabills.question3.data.Row
import com.merabills.question3.data.RowDiffUtil
import com.merabills.question3.databinding.LayoutRecyclerRowBinding

class RowAdapter: ListAdapter<Row, RowAdapter.MainViewHolder>(RowDiffUtil()) {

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