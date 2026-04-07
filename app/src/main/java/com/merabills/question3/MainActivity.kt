package com.merabills.question3

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.MutableLiveData
import androidx.metrics.performance.JankStats
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding
import com.merabills.question3.data.Box
import com.merabills.question3.data.Row
import com.merabills.question3.databinding.ActivityMainBinding
import java.util.concurrent.atomic.AtomicInteger
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    //region Jank stats tracking - do not modify
    private lateinit var jankStatsTracker: JankStats
    private val totalJankyFrames = AtomicInteger(0)
    //endregion

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rows = ArrayList<Row>()
        repeat(10_000){ rowNumber ->
            val boxes = ArrayList<Box>()
            repeat(Random(rowNumber).nextInt(1, 100)){ boxNumber ->
                boxes.add(Box(boxNumber))
            }
            rows.add(Row(rowNumber, boxes))
        }

        val rowAdapter = RowAdapter()
        findViewById<RecyclerView>(R.id.rv_main).adapter = rowAdapter
        rowAdapter.submitList(rows)

        //region Jank stats tracking - do not modify
        val totalJankyFramesLiveData = MutableLiveData(0)
        findViewById<Button>(R.id.resetButton).setOnClickListener {
//        binding.resetButton.setOnClickListener {
            totalJankyFrames.set(0)
            totalJankyFramesLiveData.value = totalJankyFrames.get()
        }

        val jankStatsListener = JankStats.OnFrameListener { frameData ->
            if (frameData.isJank)
                totalJankyFramesLiveData.postValue(totalJankyFrames.incrementAndGet())
        }
        jankStatsTracker = JankStats.createAndTrack(window, jankStatsListener)

        val jankStatsTextView = findViewById<TextView>(R.id.jankStatsTextView)
//        val jankStatsTextView = binding.jankStatsTextView
        totalJankyFramesLiveData.observe(this) { jankyFrames ->
            jankStatsTextView.text = getString(R.string.jank_stats, jankyFrames)
        }
        //endregion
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
