package com.shilpakala.showcase.activities

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.shilpakala.showcase.R
import com.shilpakala.showcase.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = ""

        animateCards()
        setupClickListeners()
    }

    private fun animateCards() {
        val slideUp = AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left)
        slideUp.duration = 500

        val cards = listOf(
            binding.cardPortfolio,
            binding.cardTimeline,
            binding.cardHeritage,
            binding.cardEnquire,
            binding.cardArtistProfile
        )

        cards.forEachIndexed { index, card ->
            val anim = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
            anim.startOffset = (index * 150).toLong()
            anim.duration = 500
            card.startAnimation(anim)
        }
    }

    private fun setupClickListeners() {
        binding.cardPortfolio.setOnClickListener {
            startActivity(Intent(this, PortfolioActivity::class.java))
        }
        binding.cardTimeline.setOnClickListener {
            startActivity(Intent(this, TimelineActivity::class.java))
        }
        binding.cardHeritage.setOnClickListener {
            startActivity(Intent(this, HeritageStoryActivity::class.java))
        }
        binding.cardEnquire.setOnClickListener {
            startActivity(Intent(this, EnquiryActivity::class.java))
        }
        binding.cardArtistProfile.setOnClickListener {
            startActivity(Intent(this, ArtistProfileActivity::class.java))
        }
        binding.btnExploreAll.setOnClickListener {
            startActivity(Intent(this, PortfolioActivity::class.java))
        }
    }
}
