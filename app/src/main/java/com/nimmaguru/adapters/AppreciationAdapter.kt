package com.nimmaguru.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nimmaguru.R
import com.nimmaguru.models.Appreciation

class AppreciationAdapter : ListAdapter<Appreciation, AppreciationAdapter.AppreciationViewHolder>(AppreciationDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppreciationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_appreciation, parent, false)
        return AppreciationViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppreciationViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class AppreciationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvMessage: TextView = itemView.findViewById(R.id.tvAppreciationMessage)
        private val tvStudent: TextView = itemView.findViewById(R.id.tvStudentName)
        private val tvGuru: TextView = itemView.findViewById(R.id.tvAppGuruName)
        private val tvDate: TextView = itemView.findViewById(R.id.tvAppDate)
        private val tvSkill: TextView = itemView.findViewById(R.id.tvAppSkill)

        fun bind(appreciation: Appreciation) {
            tvMessage.text = "\"${appreciation.message}\""
            tvStudent.text = "- ${appreciation.studentName}"
            tvGuru.text = "To: ${appreciation.guruName}"
            tvDate.text = appreciation.date
            tvSkill.text = appreciation.skill
        }
    }

    class AppreciationDiffCallback : DiffUtil.ItemCallback<Appreciation>() {
        override fun areItemsTheSame(oldItem: Appreciation, newItem: Appreciation) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Appreciation, newItem: Appreciation) = oldItem == newItem
    }
}
