package com.merabills.question3.presentation.features.mainScreen

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asFlow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.metrics.performance.JankStats
import com.merabills.question3.R
import com.merabills.question3.presentation.model.BoxUi
import com.merabills.question3.presentation.model.RowUi
import com.merabills.question3.presentation.utils.UiState
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicInteger

class MainActivity : ComponentActivity() {
    companion object {
        const val KEY_SCROLL_STATE = "NESTED_SCROLL_STATE"
        const val KEY_CHILD_ADAPTERS = "CHILD_ADAPTERS"
    }

    //region Jank stats tracking - do not modify
    private lateinit var jankStatsTracker: JankStats
    private val totalJankyFrames = AtomicInteger(0)
    val totalJankyFramesLiveData = MutableLiveData(0)

    //endregion
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //intentionally not using view/databinding here, as binding requires changes in current JankStats setup.
        setContent {
            MaterialTheme {
                Scaffold { paddingValues ->
                    val uiState by viewModel.rowState.collectAsStateWithLifecycle()
                    val jankState by totalJankyFramesLiveData.asFlow().collectAsStateWithLifecycle(0)
                    MainScreen(
                        paddingValues,
                        uiState = uiState,
                        jankState = jankState,
                        onResetButtonClick = {
                            totalJankyFramesLiveData.postValue(0)
                        },
                    ) { rowUI, boxUi ->

                    }
                }
            }
        }

        val jankStatsListener = JankStats.OnFrameListener { frameData ->
            if (frameData.isJank) totalJankyFramesLiveData.postValue(totalJankyFrames.incrementAndGet())
        }
        jankStatsTracker = JankStats.createAndTrack(window, jankStatsListener)

        //region Jank stats tracking - do not modify
//        findViewById<Button>(R.id.resetButton).setOnClickListener {
//            totalJankyFrames.set(0)
//            totalJankyFramesLiveData.value = totalJankyFrames.get()
//        }


//        val jankStatsTextView = findViewById<TextView>(R.id.jankStatsTextView)
//        totalJankyFramesLiveData.observe(this) { jankyFrames ->
//            jankStatsTextView.text = getString(R.string.jank_stats, jankyFrames)
//        }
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
