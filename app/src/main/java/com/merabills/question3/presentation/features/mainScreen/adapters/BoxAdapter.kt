package com.merabills.question3.presentation.features.mainScreen.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.merabills.question3.presentation.model.BoxUi
import com.merabills.question3.presentation.utils.BoxDiffUtil
import com.merabills.question3.databinding.LayoutRecyclerBoxBinding

class BoxAdapter(private val rowId: Int, private val onClick: (rowId: Int, boxPos: Int) -> Unit) :
    ListAdapter<BoxUi, BoxAdapter.BoxViewHolder>(BoxDiffUtil()) {

    companion object {
        const val ITEM_VIEW_TYPE_BOX = 101
    }

    init {
        setHasStableIds(true)
    }

    override fun getItemId(position: Int): Long {
        return getItem(position).id.toLong()
    }

    override fun getItemViewType(position: Int): Int {
        return ITEM_VIEW_TYPE_BOX
    }

    override fun onCreateViewHolder(group: ViewGroup, viewType: Int): BoxViewHolder {
        val binding =
            LayoutRecyclerBoxBinding.inflate(LayoutInflater.from(group.context), group, false)
        return BoxViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BoxViewHolder, position: Int) {
        val item = getItem(position)
        holder.rowId = rowId  //required to get correct row
//        holder.binding.tvRow.text = rowId.toString()   //was added for debugging
        holder.binding.tvIndex.text = item.id.toString()
        holder.binding.viewBox.setBackgroundColor(item.color)
    }

    inner class BoxViewHolder(val binding: LayoutRecyclerBoxBinding) :
        RecyclerView.ViewHolder(binding.root) {
        var rowId = -1

        init {
            binding.root.setOnClickListener {
                if (absoluteAdapterPosition < 0) return@setOnClickListener //added safety when clicking fast
                onClick.invoke(rowId, absoluteAdapterPosition)
            }
        }
    }
}