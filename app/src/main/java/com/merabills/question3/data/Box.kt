package com.merabills.question3.data

import androidx.recyclerview.widget.DiffUtil



data class Box(val number: Int)



class BoxDiffUtil : DiffUtil.ItemCallback<Box>() {
    override fun areItemsTheSame(oldItem: Box, newItem: Box): Boolean {
        return oldItem === newItem
    }

    override fun areContentsTheSame(oldItem: Box, newItem: Box): Boolean {
        return oldItem == newItem
    }
}
