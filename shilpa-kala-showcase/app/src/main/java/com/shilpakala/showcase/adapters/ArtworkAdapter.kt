package com.shilpakala.showcase.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.shilpakala.showcase.databinding.ItemArtworkBinding
import com.shilpakala.showcase.models.Artwork

class ArtworkAdapter(
    private var artworks: List<Artwork>,
    private val onClick: (Artwork) -> Unit
) : RecyclerView.Adapter<ArtworkAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemArtworkBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(artwork: Artwork) {
            binding.tvTitle.text = artwork.title
            binding.tvArtist.text = artwork.artistName
            binding.tvStyle.text = artwork.carvingStyle
            binding.tvPrice.text = artwork.price

            Glide.with(binding.root.context)
                .load(artwork.imageUrl)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .centerCrop()
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.ivArtwork)

            if (artwork.isAvailable) {
                binding.tvAvailability.text = "Available"
                binding.tvAvailability.setBackgroundColor(
                    binding.root.context.getColor(android.R.color.holo_green_dark)
                )
            } else {
                binding.tvAvailability.text = "Sold"
                binding.tvAvailability.setBackgroundColor(
                    binding.root.context.getColor(android.R.color.holo_red_dark)
                )
            }

            binding.root.setOnClickListener { onClick(artwork) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemArtworkBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(artworks[position])
    }

    override fun getItemCount() = artworks.size

    fun updateList(newList: List<Artwork>) {
        artworks = newList
        notifyDataSetChanged()
    }
}
