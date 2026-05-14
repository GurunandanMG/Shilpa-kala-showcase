package com.shilpakala.showcase.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.shilpakala.showcase.databinding.ActivityArtistProfileBinding

class ArtistProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityArtistProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityArtistProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Master Artist Profile"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        loadArtistProfile()
        setupButtons()
    }

    private fun loadArtistProfile() {
        Glide.with(this)
            .load("https://upload.wikimedia.org/wikipedia/commons/thumb/1/18/Stonecarving.jpg/400px-Stonecarving.jpg")
            .circleCrop()
            .placeholder(android.R.drawable.ic_menu_camera)
            .into(binding.ivArtistPhoto)

        binding.tvArtistName.text = "Raju Shilpi"
        binding.tvArtistTitle.text = "Master Stone Carver · Shivarapatna, Karnataka"
        binding.tvExperience.text = "32 years of practice"
        binding.tvSpeciality.text = "Hoysala & Chola temple sculpture"
        binding.tvAward.text = "Rajyotsava Award 2018 · National Craft Award 2021"
        binding.tvBio.text = """
Raju Shilpi is a third-generation shilpi (stone carver) from Shivarapatna, a small town near Shivamogga in Karnataka that has produced master carvers for over four centuries. He began training at the age of eight under his grandfather, learning to read stone — to see the sculpture that lives inside the block before a single chisel stroke is made.

His works are displayed in museums in Germany, Japan, and the United States. Despite global recognition, he continues to live and work in Shivarapatna, training young carvers from the village to carry forward this living heritage.

Each of his pieces follows the canonical rules of Shilpa Shastra — the 2,000-year-old Hindu treatise on sculpture — while embodying the quiet dignity of a man who has spent three decades in conversation with stone.

"The stone is not my material. It is my collaborator." — Raju Shilpi
        """.trimIndent()

        binding.tvWorkshopAddress.text = "Shilpi Gram, Near Hoysaleshwara Road\nShivarapatna — 577 201, Karnataka"
        binding.tvWorkshopHours.text = "Mon – Sat · 9 AM to 6 PM\n(Visits by appointment)"
    }

    private fun setupButtons() {
        binding.btnContactWhatsApp.setOnClickListener {
            val message = Uri.encode("Namaskara Raju-ji, I found your profile on Shilpa-Kala Showcase. I would like to visit your workshop and see your work in person. Could you please share your availability?")
            val uri = Uri.parse("https://wa.me/?text=$message")
            try {
                startActivity(Intent(Intent.ACTION_VIEW, uri))
            } catch (e: Exception) {
                Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnViewPortfolio.setOnClickListener {
            startActivity(Intent(this, PortfolioActivity::class.java))
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
