package com.merabills.question3.presentation.features.mainScreen.adapters

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.merabills.question3.presentation.model.BoxUi
import com.merabills.question3.presentation.utils.BoxDiffUtil
import com.merabills.question3.databinding.LayoutRecyclerBoxBinding
import com.merabills.question3.presentation.utils.getRandomColor

class BoxAdapter(private val rowId: Int, private val onClick: (rowId: Int, boxId: BoxUi) -> Unit) :
    ListAdapter<BoxUi, BoxAdapter.BoxViewHolder>(BoxDiffUtil()) {

//    init {
//        setHasStableIds(true)
//    }
//
//    override fun getItemId(position: Int): Long {
//        return getItem(position).id.toLong()
//    }

    override fun onCreateViewHolder(group: ViewGroup, viewType: Int): BoxViewHolder {
        val binding =
            LayoutRecyclerBoxBinding.inflate(LayoutInflater.from(group.context), group, false)
        return BoxViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BoxViewHolder, position: Int) {
        val item = getItem(position)
        if(!holder.isDataSet){
            holder.isDataSet = true
            holder.box = item
        }
        holder.binding.tvRow.text = rowId.toString()
        holder.binding.tvIndex.text = item.id.toString()
        holder.binding.viewBox.setBackgroundColor(getRandomColor())
    }

    inner class BoxViewHolder(val binding: LayoutRecyclerBoxBinding) :
        RecyclerView.ViewHolder(binding.root) {
        lateinit var box: BoxUi
        var isDataSet = false
        init {
            binding.root.setOnClickListener {
//                val list = ArrayList(currentList)
//                if (list.isEmpty()) return@setOnClickListener
//                list.removeAt(position)
//                submitList(list)
                Log.d("asdf BoxAdapter", "rowId: $rowId \t absolute: ${getItem(absoluteAdapterPosition).id} \t binding: ${getItem(bindingAdapterPosition).id} \t boxId: ${box.id}")
                onClick.invoke(rowId, box)
            }
        }
    }
}