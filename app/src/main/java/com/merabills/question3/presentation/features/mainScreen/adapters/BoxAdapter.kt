package com.merabills.question3.presentation.features.mainScreen.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.merabills.question3.presentation.model.BoxUi
import com.merabills.question3.presentation.utils.BoxDiffUtil
import com.merabills.question3.databinding.LayoutRecyclerBoxBinding
import com.merabills.question3.presentation.utils.getRandomColor

class BoxAdapter: ListAdapter<BoxUi, BoxAdapter.BoxViewHolder>(BoxDiffUtil()) {
    override fun onCreateViewHolder(group: ViewGroup, viewType: Int): BoxViewHolder {
        val binding = LayoutRecyclerBoxBinding.inflate(LayoutInflater.from(group.context), group, false)
        return BoxViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BoxViewHolder, position: Int) {
        val item = getItem(position)
        holder.binding.tvIndex.text = item.number.toString()
        holder.binding.viewBox.setBackgroundColor(getRandomColor())
    }

    inner class BoxViewHolder(val binding: LayoutRecyclerBoxBinding): RecyclerView.ViewHolder(binding.root)
}