package com.merabills.question3.presentation.features.mainScreen

import android.os.Bundle
import android.os.Parcelable
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.metrics.performance.JankStats
import androidx.metrics.performance.PerformanceMetricsState
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.merabills.question3.R
import com.merabills.question3.presentation.features.mainScreen.adapters.RowAdapter
import com.merabills.question3.presentation.model.BoxUi
import com.merabills.question3.presentation.model.RowUi
import com.merabills.question3.presentation.utils.UiState
import com.merabills.question3.presentation.utils.gone
import com.merabills.question3.presentation.utils.invisible
import com.merabills.question3.presentation.utils.visible
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicInteger
import kotlin.time.measureTime

class MainActivity : AppCompatActivity() {
    companion object {
        const val KEY_SCROLL_STATE = "NESTED_SCROLL_STATE"
        const val KEY_CHILD_ADAPTERS = "CHILD_ADAPTERS"
    }

    //region Jank stats tracking - do not modify
    private lateinit var jankStatsTracker: JankStats
    private val totalJankyFrames = AtomicInteger(0)

    //endregion
    private val viewModel: MainViewModel by viewModels()
    private lateinit var rowAdapter: RowAdapter
    private lateinit var pbLoading: ProgressBar
    private lateinit var recyclerView: RecyclerView
    private val provider = Provider(this)

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)

        //saving scroll states & child adapters during configuration changes
        val stateMap = rowAdapter.scrollStates
        outState.putSerializable(KEY_SCROLL_STATE, stateMap)

//        val childAdapters = rowAdapter.boxAdapterMap
//        outState.putSerializable(KEY_CHILD_ADAPTERS, childAdapters)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //intentionally not using view/databinding here, as binding requires changes in current JankStats setup.
        setContentView(R.layout.activity_main)

        initViews()
        restoreState(savedInstanceState)
        setObservers()

        //region Jank stats tracking - do not modify
        val totalJankyFramesLiveData = MutableLiveData(0)
        findViewById<Button>(R.id.resetButton).setOnClickListener {
            totalJankyFrames.set(0)
            totalJankyFramesLiveData.value = totalJankyFrames.get()
        }

        val jankStatsListener = JankStats.OnFrameListener { frameData ->
            if (frameData.isJank)
                totalJankyFramesLiveData.postValue(totalJankyFrames.incrementAndGet())
        }
        jankStatsTracker = JankStats.createAndTrack(window, jankStatsListener)

        val jankStatsTextView = findViewById<TextView>(R.id.jankStatsTextView)
        totalJankyFramesLiveData.observe(this) { jankyFrames ->
            jankStatsTextView.text = getString(R.string.jank_stats, jankyFrames)
        }
        //endregion
    }

    private fun cacheRecyclerViews() = lifecycleScope.launch(Dispatchers.IO) {

        val time = measureTime {
            val totalRows = 60
            repeat(totalRows) {
                provider.createRow()
                provider.createRowViewHolder()
            }
            repeat(190) {
                provider.createBoxAdapter()
            }

            val totalBoxes = 800
            repeat(totalBoxes) {
                provider.createBox()
                provider.createBoxViewHolder()
            }
        }

//        Log.d("asdfPerformance", "time to create cache: ${time.inWholeMilliseconds}")
//        Log.d("asdfPerformance", "ViewProvider created rows \t ${provider.rowSize()}")
//        Log.d("asdfPerformance", "ViewProvider created boxAdapters \t ${provider.boxAdapterSize()}")
//        Log.d("asdfPerformance", "ViewProvider created boxes \t ${provider.boxSize()}")
    }

    fun initViews() {
        pbLoading = findViewById(R.id.pb_loading)
        recyclerView = findViewById(R.id.rv_main)

        rowAdapter = RowAdapter(provider) listener@{ rowId, boxPos, boxAdapter ->
            val rowList = (viewModel.rowState.value as UiState.Success<ArrayList<RowUi>>).data
            var row = rowList.find { it.id == rowId }
            if (row == null) return@listener false

            val boxList = row.list.toMutableList()
            boxList.removeAt(boxPos)

            row = row.copy(list = boxList as ArrayList<BoxUi>)
            rowList.forEachIndexed { index, it ->
                if (it.id == rowId) rowList[index] = row
            }
            boxAdapter.submitList(boxList)

            viewModel.deleteData(rowId, boxPos)
        }

        recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity).also {
                it.orientation = LinearLayoutManager.VERTICAL
            }
            adapter = rowAdapter
            setHasFixedSize(true)
            setItemViewCacheSize(40)
        }
    }

    fun restoreState(savedInstanceState: Bundle?) {
        //restoring scroll states & child adapters after configuration changes
        val savedScrolls = savedInstanceState?.getSerializable(KEY_SCROLL_STATE) as? HashMap<Int, Parcelable?>
        if (savedScrolls != null) {
            rowAdapter.scrollStates.putAll(savedScrolls)
        }
//        val childAdapters = savedInstanceState?.getSerializable(KEY_CHILD_ADAPTERS) as? HashMap<Int, BoxAdapter>
//        if (childAdapters != null) {
//            rowAdapter.boxAdapterMap.putAll(childAdapters)
//        }
    }

    fun setObservers() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
//                if (!viewModel.isCacheLoaded) {
                    val job = cacheRecyclerViews()
//                    viewModel.isCacheLoaded = true
                    job.join()
//                }
                viewModel.rowState.collect {
                    when (it) {
                        is UiState.Error -> {/*Show error state ui*/ }
                        UiState.Loading -> {
                            recyclerView.invisible()
                            pbLoading.visible()
                        }
                        is UiState.Success<ArrayList<RowUi>> -> {
                            if(pbLoading.visibility != View.GONE) pbLoading.gone()
                            if(pbLoading.visibility != View.VISIBLE) recyclerView.visible()
                            rowAdapter.submitList(it.data)
                        }
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()

        //region Jank stats tracking - do not modify
        if (::jankStatsTracker.isInitialized) {
            jankStatsTracker.isTrackingEnabled = true
        }
        //endregion
    }

    override fun onPause() {
        super.onPause()

        //region Jank stats tracking - do not modify
        if (::jankStatsTracker.isInitialized) {
            jankStatsTracker.isTrackingEnabled = false
        }
        //endregion
    }
}
