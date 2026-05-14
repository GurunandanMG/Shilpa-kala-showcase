package com.shilpakala.showcase.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.shilpakala.showcase.databinding.ActivityEnquiryBinding
import com.shilpakala.showcase.utils.DataProvider

class EnquiryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEnquiryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEnquiryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Order Enquiry"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        setupArtworkSpinner()
        setupSendButton()
    }

    private fun setupArtworkSpinner() {
        val artworks = DataProvider.getArtworks()
        val titles = listOf("Select an artwork…") + artworks.map { "${it.title} — ${it.price}" }
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, titles)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerArtwork.adapter = adapter
    }

    private fun setupSendButton() {
        binding.btnSendWhatsApp.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val phone = binding.etPhone.text.toString().trim()
            val artworkPosition = binding.spinnerArtwork.selectedItemPosition
            val customRequest = binding.etCustomRequest.text.toString().trim()
            val budget = binding.etBudget.text.toString().trim()

            if (name.isEmpty()) {
                binding.etName.error = "Please enter your name"
                return@setOnClickListener
            }

            val artworks = DataProvider.getArtworks()
            val selectedArtwork = if (artworkPosition > 0) artworks[artworkPosition - 1] else null

            val artworkLine = selectedArtwork?.let {
                "• Artwork of Interest: ${it.title} (Ref #SK-${it.id})\n• Listed Price: ${it.price}"
            } ?: "• Custom order / general enquiry"

            val message = buildWhatsAppMessage(name, phone, artworkLine, customRequest, budget)
            sendViaWhatsApp(message)
        }
    }

    private fun buildWhatsAppMessage(
        name: String,
        phone: String,
        artworkLine: String,
        customRequest: String,
        budget: String
    ): String {
        val sb = StringBuilder()
        sb.appendLine("🙏 *Shilpa-Kala Showcase — Enquiry*")
        sb.appendLine()
        sb.appendLine("*Buyer Details*")
        sb.appendLine("• Name: $name")
        if (phone.isNotEmpty()) sb.appendLine("• Contact: $phone")
        sb.appendLine()
        sb.appendLine("*Artwork Details*")
        sb.appendLine(artworkLine)
        if (budget.isNotEmpty()) sb.appendLine("• My Budget: $budget")
        sb.appendLine()
        if (customRequest.isNotEmpty()) {
            sb.appendLine("*Custom Requirements*")
            sb.appendLine(customRequest)
            sb.appendLine()
        }
        sb.appendLine("I am interested in acquiring this piece. Please share:")
        sb.appendLine("1. High-resolution photographs")
        sb.appendLine("2. Shipping & packaging details")
        sb.appendLine("3. Payment terms")
        sb.appendLine("4. Expected delivery timeline")
        sb.appendLine()
        sb.appendLine("Thank you for preserving India's sculptural heritage! 🇮🇳")
        return sb.toString()
    }

    private fun sendViaWhatsApp(message: String) {
        val encoded = Uri.encode(message)
        val uri = Uri.parse("https://wa.me/?text=$encoded")
        val intent = Intent(Intent.ACTION_VIEW, uri)
        try {
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "WhatsApp not installed. Message copied to clipboard.", Toast.LENGTH_LONG).show()
            val clipboard = getSystemService(CLIPBOARD_SERVICE) as android.content.ClipboardManager
            clipboard.setPrimaryClip(android.content.ClipData.newPlainText("WhatsApp Message", message))
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
