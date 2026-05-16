package com.nimmaguru.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nimmaguru.R
import com.nimmaguru.models.Session

class SessionAdapter : ListAdapter<Session, SessionAdapter.SessionViewHolder>(SessionDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SessionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_session, parent, false)
        return SessionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SessionViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class SessionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvSubject: TextView = itemView.findViewById(R.id.tvSessionSubject)
        private val tvGuru: TextView = itemView.findViewById(R.id.tvSessionGuru)
        private val tvDate: TextView = itemView.findViewById(R.id.tvSessionDate)
        private val tvTime: TextView = itemView.findViewById(R.id.tvSessionTime)
        private val tvVenue: TextView = itemView.findViewById(R.id.tvSessionVenue)
        private val tvDescription: TextView = itemView.findViewById(R.id.tvSessionDescription)
        private val tvSeats: TextView = itemView.findViewById(R.id.tvSeatsInfo)
        private val progressSeats: ProgressBar = itemView.findViewById(R.id.progressSeats)

        fun bind(session: Session) {
            tvSubject.text = session.subject
            tvGuru.text = "By ${session.guruName}"
            tvDate.text = session.date
            tvTime.text = session.time
            tvVenue.text = session.venue
            tvDescription.text = session.description
            tvSeats.text = "${session.enrolledStudents}/${session.maxStudents} seats filled"
            progressSeats.max = session.maxStudents
            progressSeats.progress = session.enrolledStudents
        }
    }

    class SessionDiffCallback : DiffUtil.ItemCallback<Session>() {
        override fun areItemsTheSame(oldItem: Session, newItem: Session) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Session, newItem: Session) = oldItem == newItem
    }
}
