package com.merabills.question3.data

import androidx.recyclerview.widget.DiffUtil



data class Row(val number: Int, val list: ArrayList<Box>)



class RowDiffUtil : DiffUtil.ItemCallback<Row>() {
    override fun areItemsTheSame(oldItem: Row, newItem: Row): Boolean {
        return oldItem === newItem
    }

    override fun areContentsTheSame(oldItem: Row, newItem: Row): Boolean {
        return oldItem == newItem
    }
}

