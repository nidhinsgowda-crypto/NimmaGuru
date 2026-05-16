package com.nimmaguru.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nimmaguru.R
import com.nimmaguru.models.Guru

class TopGuruAdapter(
    private val gurus: List<Guru>,
    private val onGuruClick: (Guru) -> Unit
) : RecyclerView.Adapter<TopGuruAdapter.TopGuruViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TopGuruViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_top_guru, parent, false)
        return TopGuruViewHolder(view)
    }

    override fun onBindViewHolder(holder: TopGuruViewHolder, position: Int) {
        holder.bind(gurus[position], position + 1)
    }

    override fun getItemCount() = gurus.size

    inner class TopGuruViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvRank: TextView = itemView.findViewById(R.id.tvRank)
        private val tvName: TextView = itemView.findViewById(R.id.tvTopGuruName)
        private val tvSkills: TextView = itemView.findViewById(R.id.tvTopGuruSkills)
        private val tvAppreciations: TextView = itemView.findViewById(R.id.tvTopGuruAppreciations)
        private val ivAvatar: ImageView = itemView.findViewById(R.id.ivTopGuruAvatar)

        fun bind(guru: Guru, rank: Int) {
            tvRank.text = "#$rank"
            tvName.text = guru.name
            tvSkills.text = guru.skills.joinToString(", ")
            tvAppreciations.text = "${guru.appreciationCount} Thank You notes"

            val resId = itemView.context.resources.getIdentifier(
                guru.image, "drawable", itemView.context.packageName
            )
            if (resId != 0) {
                ivAvatar.setImageResource(resId)
            } else {
                ivAvatar.setImageResource(R.drawable.ic_guru_placeholder)
            }

            itemView.setOnClickListener { onGuruClick(guru) }
        }
    }
}
