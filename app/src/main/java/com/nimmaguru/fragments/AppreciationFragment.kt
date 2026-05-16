package com.nimmaguru.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.nimmaguru.adapters.AppreciationAdapter
import com.nimmaguru.databinding.FragmentAppreciationBinding
import com.nimmaguru.models.Guru
import com.nimmaguru.viewmodels.AppreciationViewModel

class AppreciationFragment : Fragment() {

    private var _binding: FragmentAppreciationBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AppreciationViewModel by viewModels()
    private var selectedGuru: Guru? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAppreciationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val appreciationAdapter = AppreciationAdapter()
        binding.rvAppreciations.layoutManager = LinearLayoutManager(requireContext())
        binding.rvAppreciations.adapter = appreciationAdapter

        // Guru dropdown
        viewModel.gurus.observe(viewLifecycleOwner) { gurus ->
            val guruNames = gurus.map { it.name }
            val adapter = ArrayAdapter(requireContext(),
                android.R.layout.simple_dropdown_item_1line, guruNames)
            binding.actvGuruSelect.setAdapter(adapter)
            binding.actvGuruSelect.setOnItemClickListener { _, _, position, _ ->
                selectedGuru = gurus[position]
            }
        }

        // Appreciations list
        viewModel.appreciations.observe(viewLifecycleOwner) { appreciations ->
            appreciationAdapter.submitList(appreciations)
        }

        // Submit button
        binding.btnSubmit.setOnClickListener {
            val studentName = binding.etStudentName.text?.toString()?.trim() ?: ""
            val message = binding.etMessage.text?.toString()?.trim() ?: ""
            val guru = selectedGuru

            if (studentName.isEmpty()) {
                binding.etStudentName.error = "Please enter your name"
                return@setOnClickListener
            }
            if (guru == null) {
                binding.actvGuruSelect.error = "Please select a Guru"
                return@setOnClickListener
            }
            if (message.isEmpty()) {
                binding.etMessage.error = "Please write a message"
                return@setOnClickListener
            }

            viewModel.postAppreciation(
                guruId = guru.id,
                guruName = guru.name,
                studentName = studentName,
                message = message,
                skill = guru.skills.firstOrNull() ?: "General"
            )
        }

        // Success feedback
        viewModel.postSuccess.observe(viewLifecycleOwner) { success ->
            if (success) {
                Toast.makeText(requireContext(), "Thank You note posted!", Toast.LENGTH_SHORT).show()
                binding.etStudentName.text?.clear()
                binding.etMessage.text?.clear()
                binding.actvGuruSelect.text?.clear()
                selectedGuru = null
                viewModel.resetPostSuccess()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
