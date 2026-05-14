package com.shilpakala.showcase.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.shilpakala.showcase.R
import com.shilpakala.showcase.adapters.ArtworkAdapter
import com.shilpakala.showcase.databinding.ActivityPortfolioBinding
import com.shilpakala.showcase.models.Artwork
import com.shilpakala.showcase.utils.DataProvider

class PortfolioActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPortfolioBinding
    private lateinit var adapter: ArtworkAdapter
    private var allArtworks: List<Artwork> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPortfolioBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Artist Portfolio"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        allArtworks = DataProvider.getArtworks()
        setupRecyclerView()
        setupFilter()
    }

    private fun setupRecyclerView() {
        adapter = ArtworkAdapter(allArtworks) { artwork ->
            val intent = Intent(this, ArtworkDetailActivity::class.java)
            intent.putExtra("artwork_id", artwork.id)
            startActivity(intent)
        }
        binding.rvArtworks.layoutManager = GridLayoutManager(this, 2)
        binding.rvArtworks.adapter = adapter
    }

    private fun setupFilter() {
        val styles = listOf("All Styles") +
                allArtworks.map { it.carvingStyle }.distinct()
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, styles)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerFilter.adapter = spinnerAdapter

        binding.spinnerFilter.onItemSelectedListener =
            object : android.widget.AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: android.widget.AdapterView<*>?,
                    view: android.view.View?,
                    position: Int,
                    id: Long
                ) {
                    val selected = styles[position]
                    val filtered = if (selected == "All Styles") allArtworks
                    else allArtworks.filter { it.carvingStyle == selected }
                    adapter.updateList(filtered)
                }

                override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
            }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
