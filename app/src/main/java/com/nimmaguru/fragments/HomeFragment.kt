package com.nimmaguru.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.nimmaguru.R
import com.nimmaguru.adapters.TopGuruAdapter
import com.nimmaguru.databinding.FragmentHomeBinding
import com.nimmaguru.viewmodels.HomeViewModel

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Quick action buttons
        binding.btnFindGuru.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_search)
        }
        binding.btnViewClasses.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_calendar)
        }
        binding.btnSayThanks.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_appreciation)
        }

        // Observe stats
        viewModel.totalGurus.observe(viewLifecycleOwner) { count ->
            binding.tvTotalGurus.text = count.toString()
        }
        viewModel.totalStudents.observe(viewLifecycleOwner) { count ->
            binding.tvTotalStudents.text = count.toString()
        }

        // Wall of Fame
        binding.rvTopGurus.layoutManager = LinearLayoutManager(requireContext())
        viewModel.topGurus.observe(viewLifecycleOwner) { topGurus ->
            binding.rvTopGurus.adapter = TopGuruAdapter(topGurus) { guru ->
                val bundle = Bundle().apply { putInt("guruId", guru.id) }
                findNavController().navigate(R.id.action_home_to_guruDetail, bundle)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
