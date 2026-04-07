package com.merabills.question3.presentation.utils

import androidx.recyclerview.widget.DiffUtil
import com.merabills.question3.presentation.model.BoxUi

class BoxDiffUtil : DiffUtil.ItemCallback<BoxUi>() {
    override fun areItemsTheSame(oldItem: BoxUi, newItem: BoxUi): Boolean {
        return oldItem === newItem
    }

    override fun areContentsTheSame(oldItem: BoxUi, newItem: BoxUi): Boolean {
        return oldItem == newItem
    }
}