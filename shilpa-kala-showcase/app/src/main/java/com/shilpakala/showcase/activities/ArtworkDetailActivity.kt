package com.shilpakala.showcase.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.shilpakala.showcase.databinding.ActivityArtworkDetailBinding
import com.shilpakala.showcase.utils.DataProvider

class ArtworkDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityArtworkDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityArtworkDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val artworkId = intent.getIntExtra("artwork_id", -1)
        val artwork = DataProvider.getArtworks().find { it.id == artworkId }

        if (artwork == null) {
            finish()
            return
        }

        supportActionBar?.title = artwork.title

        // Load image with Glide + PhotoView zoom support
        Glide.with(this)
            .load(artwork.imageUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .into(binding.ivArtworkZoom)

        binding.tvTitle.text = artwork.title
        binding.tvArtist.text = "by ${artwork.artistName}"
        binding.tvDescription.text = artwork.description
        binding.tvStyle.text = artwork.carvingStyle
        binding.tvMaterial.text = artwork.material
        binding.tvDimensions.text = artwork.dimensions
        binding.tvPrice.text = artwork.price

        if (artwork.isAvailable) {
            binding.tvAvailability.text = "Available"
            binding.tvAvailability.setBackgroundResource(android.R.color.holo_green_light)
        } else {
            binding.tvAvailability.text = "Sold"
            binding.tvAvailability.setBackgroundResource(android.R.color.holo_red_light)
        }

        binding.btnEnquireNow.setOnClickListener {
            launchWhatsAppEnquiry(artwork.id, artwork.title, artwork.artistName, artwork.price)
        }

        binding.btnShare.setOnClickListener {
            shareArtwork(artwork.title, artwork.artistName, artwork.price)
        }
    }

    private fun launchWhatsAppEnquiry(id: Int, title: String, artist: String, price: String) {
        val message = """
Hello! I found your work on Shilpa-Kala Showcase.

*Artwork Enquiry — Ref #SK-$id*

• Sculpture: $title
• Artist: $artist
• Listed Price: $price

I am interested in learning more about this piece. Please share:
1. High-resolution photographs
2. Available shipping options
3. Customisation possibilities
4. Payment terms

Thank you for preserving this beautiful art form!
        """.trimIndent()

        val encodedMessage = Uri.encode(message)
        val whatsappUri = Uri.parse("https://wa.me/?text=$encodedMessage")
        val intent = Intent(Intent.ACTION_VIEW, whatsappUri)
        try {
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
        }
    }

    private fun shareArtwork(title: String, artist: String, price: String) {
        val shareText = "Check out this stunning sculpture '$title' by $artist — $price. Discover more traditional Indian stone carvings on Shilpa-Kala Showcase!"
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        startActivity(Intent.createChooser(intent, "Share Artwork"))
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
