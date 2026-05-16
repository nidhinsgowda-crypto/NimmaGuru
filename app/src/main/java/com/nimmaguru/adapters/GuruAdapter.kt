package com.nimmaguru.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.nimmaguru.R
import com.nimmaguru.models.Guru

class GuruAdapter(
    private val onGuruClick: (Guru) -> Unit
) : ListAdapter<Guru, GuruAdapter.GuruViewHolder>(GuruDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GuruViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_guru, parent, false)
        return GuruViewHolder(view)
    }

    override fun onBindViewHolder(holder: GuruViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class GuruViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvName: TextView = itemView.findViewById(R.id.tvGuruName)
        private val tvVillage: TextView = itemView.findViewById(R.id.tvGuruVillage)
        private val tvQualification: TextView = itemView.findViewById(R.id.tvGuruQualification)
        private val tvFreeHours: TextView = itemView.findViewById(R.id.tvGuruFreeHours)
        private val ratingBar: RatingBar = itemView.findViewById(R.id.ratingBarGuru)
        private val tvStudents: TextView = itemView.findViewById(R.id.tvStudentsHelped)
        private val chipGroup: ChipGroup = itemView.findViewById(R.id.chipGroupSkills)
        private val ivGuru: ImageView = itemView.findViewById(R.id.ivGuruAvatar)

        fun bind(guru: Guru) {
            tvName.text = guru.name
            tvVillage.text = "${guru.village}, ${guru.street}"
            tvQualification.text = guru.qualification
            tvFreeHours.text = guru.freeHours
            ratingBar.rating = guru.rating
            tvStudents.text = "${guru.studentsHelped} students helped"

            chipGroup.removeAllViews()
            guru.skills.forEach { skill ->
                val chip = Chip(itemView.context)
                chip.text = skill
                chip.isClickable = false
                chip.setChipBackgroundColorResource(R.color.chip_skill_bg)
                chip.setTextColor(itemView.context.getColor(R.color.chip_skill_text))
                chipGroup.addView(chip)
            }

            val resId = itemView.context.resources.getIdentifier(
                guru.image, "drawable", itemView.context.packageName
            )
            if (resId != 0) {
                ivGuru.setImageResource(resId)
            } else {
                ivGuru.setImageResource(R.drawable.ic_guru_placeholder)
            }

            itemView.setOnClickListener { onGuruClick(guru) }
        }
    }

    class GuruDiffCallback : DiffUtil.ItemCallback<Guru>() {
        override fun areItemsTheSame(oldItem: Guru, newItem: Guru) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Guru, newItem: Guru) = oldItem == newItem
    }
}
