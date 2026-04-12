package com.merabills.question3.presentation.features.mainScreen

import android.os.Bundle
import android.os.Parcelable
import android.util.Log
import android.widget.Button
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
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicInteger

class MainActivity : AppCompatActivity() {
    companion object {
        const val KEY_SCROLL_STATE = "NESTED_SCROLL_STATE"
        const val KEY_CHILD_ADAPTERS = "CHILD_ADAPTERS"

        lateinit var metricsStateHolder: PerformanceMetricsState.Holder
    }

    //region Jank stats tracking - do not modify
    private lateinit var jankStatsTracker: JankStats
    private val totalJankyFrames = AtomicInteger(0)

    //endregion
    private val viewModel: MainViewModel by viewModels()
    private lateinit var rowAdapter: RowAdapter

    private val viewProvider = ViewProvider(this)

    private fun cacheViews() {
        lifecycleScope.launch(Dispatchers.IO) {

            val totalRows = 150
            repeat(totalRows) {
                viewProvider.createRow()
                viewProvider.createBoxAdapter()
            }

            val totalBoxes = 10_000
            repeat(totalBoxes) {
                viewProvider.createBox()
            }

            Log.d("asdfPerformance", "ViewProvider created $totalRows rows \t ${viewProvider.rowSize()}")
            Log.d("asdfPerformance", "ViewProvider created $totalRows boxes \t ${viewProvider.boxSize()}")
        }
    }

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
        cacheViews()
        //intentionally not using view/databinding here, as binding requires changes in current JankStats setup.
        setContentView(R.layout.activity_main)

        // Metrics state holder can be retrieved regardless of JankStats initialization.
        metricsStateHolder = PerformanceMetricsState.getHolderForHierarchy(findViewById(android.R.id.content))

        // Initialize JankStats with an aggregator for the current window.
//        jankStatsAggregator = JankStatsAggregator(window, jankStatsListener)

        // Add the Activity name as state.
        metricsStateHolder.state?.putState("Activity", javaClass.simpleName)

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
            if (frameData.isJank) {
                totalJankyFramesLiveData.postValue(totalJankyFrames.incrementAndGet())
                Log.d("asdfframe", frameData.toString())
            }
        }
        jankStatsTracker = JankStats.createAndTrack(window, jankStatsListener)

        val jankStatsTextView = findViewById<TextView>(R.id.jankStatsTextView)
        totalJankyFramesLiveData.observe(this) { jankyFrames ->
            jankStatsTextView.text = getString(R.string.jank_stats, jankyFrames)
        }
        //endregion
    }

    fun initViews() {
//        val time = measureTime {
//            val list = ArrayList<TextView>()
//            repeat(300){
//                val textView = TextView(this)
//                textView.layoutParams = ViewGroup.LayoutParams(32.dp, 32.dp)
//                textView.gravity = Gravity.CENTER
//                textView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10f)
//                list.add(textView)
//            }
//        }
//        findViewById<Button>(R.id.resetButton).text = time.inWholeMilliseconds.toString()
//        Log.i("asdf time", "${time.inWholeMilliseconds}")

        rowAdapter = RowAdapter(viewProvider) listener@{ rowId, boxPos, boxAdapter ->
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

        findViewById<RecyclerView>(R.id.rv_main).apply {
            layoutManager = LinearLayoutManager(this@MainActivity).also {
                it.orientation = LinearLayoutManager.VERTICAL
            }
            adapter = rowAdapter
            setHasFixedSize(true)
            setItemViewCacheSize(10)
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
                viewModel.rowState.collect {
                    when (it) {
                        is UiState.Error -> {/*TODO: Show error state ui*/ }
                        UiState.Loading -> {/*TODO: Show loading state ui*/ }
                        is UiState.Success<ArrayList<RowUi>> -> {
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
