package com.shilpakala.showcase.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.shilpakala.showcase.adapters.TimelineAdapter
import com.shilpakala.showcase.databinding.ActivityTimelineBinding
import com.shilpakala.showcase.utils.DataProvider

class TimelineActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTimelineBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTimelineBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "From Block to Sculpture"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val steps = DataProvider.getTimelineSteps()
        val adapter = TimelineAdapter(steps)
        binding.rvTimeline.layoutManager = LinearLayoutManager(this)
        binding.rvTimeline.adapter = adapter
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
