package com.shilpakala.showcase.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.shilpakala.showcase.adapters.HeritageAdapter
import com.shilpakala.showcase.databinding.ActivityHeritageStoryBinding
import com.shilpakala.showcase.utils.DataProvider

class HeritageStoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHeritageStoryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHeritageStoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Heritage Stories"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val styles = DataProvider.getHeritageStyles()
        val adapter = HeritageAdapter(styles)
        binding.rvHeritage.layoutManager = LinearLayoutManager(this)
        binding.rvHeritage.adapter = adapter
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
