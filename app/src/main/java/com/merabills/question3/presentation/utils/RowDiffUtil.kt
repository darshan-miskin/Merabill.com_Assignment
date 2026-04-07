package com.merabills.question3.presentation.utils

import androidx.recyclerview.widget.DiffUtil
import com.merabills.question3.presentation.model.RowUi

class RowDiffUtil : DiffUtil.ItemCallback<RowUi>() {
    override fun areItemsTheSame(oldItem: RowUi, newItem: RowUi): Boolean {
        return oldItem === newItem
    }

    override fun areContentsTheSame(oldItem: RowUi, newItem: RowUi): Boolean {
        return oldItem == newItem
    }
}