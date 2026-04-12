package com.merabills.question3.presentation.features.mainScreen.adapters

import android.util.TypedValue
import android.view.Gravity
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.merabills.question3.presentation.features.mainScreen.MainActivity
import com.merabills.question3.presentation.features.mainScreen.ViewProvider
import com.merabills.question3.presentation.model.BoxUi
import com.merabills.question3.presentation.utils.BoxDiffUtil
import com.merabills.question3.presentation.utils.dp

class BoxAdapter(
) : ListAdapter<BoxUi, BoxAdapter.BoxViewHolder>(BoxDiffUtil()) {

    companion object {
        const val ITEM_VIEW_TYPE_BOX = 101
    }

    lateinit var viewProvider: ViewProvider
    var rowId: Int = -1
    lateinit var onClick: (rowId: Int, boxPos: Int) -> Unit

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
//        val textView = TextView(group.context)
//        textView.layoutParams = ViewGroup.LayoutParams(32.dp, 32.dp)
//        textView.gravity = Gravity.CENTER
//        textView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10f)
//        MainActivity.metricsStateHolder.state?.putState("onCreateViewHolder", "onCreateViewHolder")
//        return BoxViewHolder(textView)
        return BoxViewHolder(viewProvider.acquireBox())
    }

    override fun onBindViewHolder(holder: BoxViewHolder, position: Int) {
        val item = getItem(position)
        holder.rowId = rowId  //required to get correct row
        holder.textView.text = item.id.toString()
        holder.textView.setBackgroundColor(item.color)
    }

    inner class BoxViewHolder(val textView: TextView) :
        RecyclerView.ViewHolder(textView) {
        var rowId = -1

        init {
            textView.setOnClickListener {
                if (absoluteAdapterPosition < 0) return@setOnClickListener //added safety when clicking fast
                onClick.invoke(rowId, absoluteAdapterPosition)
            }
        }
    }
}