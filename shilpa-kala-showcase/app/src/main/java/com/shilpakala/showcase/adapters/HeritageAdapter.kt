package com.shilpakala.showcase.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.shilpakala.showcase.databinding.ItemHeritageBinding
import com.shilpakala.showcase.models.HeritageStyle

class HeritageAdapter(
    private val styles: List<HeritageStyle>
) : RecyclerView.Adapter<HeritageAdapter.ViewHolder>() {

    private var expandedPosition = -1

    inner class ViewHolder(private val binding: ItemHeritageBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(style: HeritageStyle, isExpanded: Boolean) {
            binding.tvStyleName.text = style.name
            binding.tvOrigin.text = "Origin: ${style.origin}"
            binding.tvPeriod.text = "Period: ${style.period}"

            Glide.with(binding.root.context)
                .load(style.imageUrl)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .centerCrop()
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.ivStyleImage)

            binding.tvDescription.text = style.description

            val characteristics = style.characteristics.joinToString("\n") { "• $it" }
            binding.tvCharacteristics.text = characteristics

            binding.expandableContent.visibility = if (isExpanded) View.VISIBLE else View.GONE
            binding.ivExpand.rotation = if (isExpanded) 180f else 0f

            binding.cardHeader.setOnClickListener {
                val previousExpanded = expandedPosition
                expandedPosition = if (isExpanded) -1 else adapterPosition
                if (previousExpanded != -1) notifyItemChanged(previousExpanded)
                notifyItemChanged(adapterPosition)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHeritageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(styles[position], position == expandedPosition)
    }

    override fun getItemCount() = styles.size
}
