package com.shilpakala.showcase.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.shilpakala.showcase.databinding.ItemTimelineBinding
import com.shilpakala.showcase.models.TimelineStep

class TimelineAdapter(
    private val steps: List<TimelineStep>
) : RecyclerView.Adapter<TimelineAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemTimelineBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(step: TimelineStep, isLast: Boolean) {
            binding.tvStepNumber.text = "Step ${step.stepNumber}"
            binding.tvStepTitle.text = step.title
            binding.tvStepDescription.text = step.description
            binding.tvDuration.text = "⏱ ${step.duration}"

            Glide.with(binding.root.context)
                .load(step.imageUrl)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .centerCrop()
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.ivStepImage)

            if (isLast) {
                binding.viewConnector.visibility = android.view.View.INVISIBLE
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTimelineBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(steps[position], position == steps.size - 1)
    }

    override fun getItemCount() = steps.size
}
