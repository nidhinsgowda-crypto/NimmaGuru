package com.nimmaguru.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.chip.Chip
import com.nimmaguru.R
import com.nimmaguru.adapters.GuruAdapter
import com.nimmaguru.databinding.FragmentSearchBinding
import com.nimmaguru.viewmodels.SearchViewModel

class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SearchViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val guruAdapter = GuruAdapter { guru ->
            val bundle = Bundle().apply { putInt("guruId", guru.id) }
            findNavController().navigate(R.id.action_search_to_guruDetail, bundle)
        }
        binding.rvGurus.layoutManager = LinearLayoutManager(requireContext())
        binding.rvGurus.adapter = guruAdapter

        // Search
        binding.etSearch.addTextChangedListener { text ->
            viewModel.search(text?.toString() ?: "")
        }

        // Skill filter chips
        viewModel.allSkills.observe(viewLifecycleOwner) { skills ->
            binding.chipGroupFilter.removeAllViews()
            skills.forEach { skill ->
                val chip = Chip(requireContext())
                chip.text = skill
                chip.isCheckable = true
                chip.setChipBackgroundColorResource(R.color.chip_skill_bg)
                chip.setOnCheckedChangeListener { _, _ ->
                    viewModel.toggleSkill(skill)
                }
                binding.chipGroupFilter.addView(chip)
            }
        }

        // Update chip states when selected skills change
        viewModel.selectedSkills.observe(viewLifecycleOwner) { selected ->
            for (i in 0 until binding.chipGroupFilter.childCount) {
                val chip = binding.chipGroupFilter.getChildAt(i) as? Chip
                chip?.let {
                    it.isChecked = selected.contains(it.text.toString())
                }
            }
        }

        // Results
        viewModel.filteredGurus.observe(viewLifecycleOwner) { gurus ->
            guruAdapter.submitList(gurus)
            binding.tvNoResults.visibility = if (gurus.isEmpty()) View.VISIBLE else View.GONE
            binding.rvGurus.visibility = if (gurus.isEmpty()) View.GONE else View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
