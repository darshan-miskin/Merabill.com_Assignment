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

class BoxAdapter(private val rowId: Int, private val onClick: (rowPos: Int, boxPos: Int, adapter: BoxAdapter) -> Unit) :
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
        holder.box = item
        holder.rowId = rowId  //required to get correct row
        holder.adapter = this
        holder.binding.tvRow.text = rowId.toString()
        holder.binding.tvIndex.text = item.id.toString()
        holder.binding.viewBox.setBackgroundColor(getRandomColor())
    }

    inner class BoxViewHolder(val binding: LayoutRecyclerBoxBinding) :
        RecyclerView.ViewHolder(binding.root) {
        lateinit var box: BoxUi
        var rowId = -1
        lateinit var adapter: BoxAdapter

        init {
            binding.root.setOnClickListener {
                Log.d("asdf BoxAdapter","boxIndex: $absoluteAdapterPosition \t boxUi.id: ${box.id}")
//                val boxList = ArrayList(currentList) //currentList is wrong and outdated!
//                boxList.removeAt(absoluteAdapterPosition)   //absoluteAdapterPosition & box.id are correct
//                submitList(boxList)

                onClick.invoke(rowId, absoluteAdapterPosition, adapter)
            }
        }
    }
}