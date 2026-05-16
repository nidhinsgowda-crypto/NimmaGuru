package com.nimmaguru.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.chip.Chip
import com.nimmaguru.R
import com.nimmaguru.adapters.SessionAdapter
import com.nimmaguru.databinding.FragmentCalendarBinding
import com.nimmaguru.viewmodels.CalendarViewModel

class CalendarFragment : Fragment() {

    private var _binding: FragmentCalendarBinding? = null
    private val binding get() = _binding!!
    private val viewModel: CalendarViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCalendarBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sessionAdapter = SessionAdapter()
        binding.rvSessions.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSessions.adapter = sessionAdapter

        // Date filter chips
        viewModel.availableDates.observe(viewLifecycleOwner) { dates ->
            binding.chipGroupDates.removeAllViews()

            // Add "All" chip
            val allChip = Chip(requireContext())
            allChip.text = getString(R.string.all_dates)
            allChip.isCheckable = true
            allChip.isChecked = true
            allChip.setOnClickListener { viewModel.filterByDate("") }
            binding.chipGroupDates.addView(allChip)

            dates.forEach { date ->
                val chip = Chip(requireContext())
                chip.text = date
                chip.isCheckable = true
                chip.setOnClickListener { viewModel.filterByDate(date) }
                binding.chipGroupDates.addView(chip)
            }
        }

        // Sessions list
        viewModel.filteredSessions.observe(viewLifecycleOwner) { sessions ->
            sessionAdapter.submitList(sessions)
            binding.tvNoSessions.visibility = if (sessions.isEmpty()) View.VISIBLE else View.GONE
            binding.rvSessions.visibility = if (sessions.isEmpty()) View.GONE else View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
