package com.nimmaguru.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.nimmaguru.databinding.FragmentGuruProfileBinding
import com.nimmaguru.utils.JsonDataManager
import org.json.JSONArray
import org.json.JSONObject

class GuruProfileFragment : Fragment() {

    private var _binding: FragmentGuruProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGuruProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Load existing profile if any
        loadProfile()

        binding.btnSaveProfile.setOnClickListener {
            saveProfile()
        }
    }

    private fun loadProfile() {
        val json = JsonDataManager.loadFromInternal(requireContext(), "guru_profile.json")
        if (json != null) {
            val obj = JSONObject(json)
            binding.etProfileName.setText(obj.optString("name", ""))
            binding.etProfileVillage.setText(obj.optString("village", ""))
            binding.etProfileStreet.setText(obj.optString("street", ""))
            binding.etProfileQualification.setText(obj.optString("qualification", ""))
            binding.etProfileSkills.setText(obj.optString("skills", ""))
            binding.etProfileFreeHours.setText(obj.optString("freeHours", ""))
            binding.etProfilePhone.setText(obj.optString("phone", ""))
            binding.etProfileBio.setText(obj.optString("bio", ""))
        }
    }

    private fun saveProfile() {
        val name = binding.etProfileName.text?.toString()?.trim() ?: ""
        val village = binding.etProfileVillage.text?.toString()?.trim() ?: ""
        val street = binding.etProfileStreet.text?.toString()?.trim() ?: ""
        val qualification = binding.etProfileQualification.text?.toString()?.trim() ?: ""
        val skills = binding.etProfileSkills.text?.toString()?.trim() ?: ""
        val freeHours = binding.etProfileFreeHours.text?.toString()?.trim() ?: ""
        val phone = binding.etProfilePhone.text?.toString()?.trim() ?: ""
        val bio = binding.etProfileBio.text?.toString()?.trim() ?: ""

        if (name.isEmpty()) {
            binding.etProfileName.error = "Please enter your name"
            return
        }

        val profile = JSONObject()
        profile.put("name", name)
        profile.put("village", village)
        profile.put("street", street)
        profile.put("qualification", qualification)
        profile.put("skills", skills)
        profile.put("freeHours", freeHours)
        profile.put("phone", phone)
        profile.put("bio", bio)

        JsonDataManager.saveToInternal(requireContext(), "guru_profile.json", profile.toString())

        // Also add to gurus list
        addToGurusList(name, village, street, qualification, skills, freeHours, phone, bio)

        Toast.makeText(requireContext(), "Profile saved successfully!", Toast.LENGTH_SHORT).show()
    }

    private fun addToGurusList(
        name: String, village: String, street: String, qualification: String,
        skills: String, freeHours: String, phone: String, bio: String
    ) {
        val json = JsonDataManager.loadOrInitialize(
            requireContext(), "gurus.json", "gurus_data.json"
        )
        val jsonArray = JSONArray(json)

        // Check if profile already exists by phone
        var existingIndex = -1
        for (i in 0 until jsonArray.length()) {
            if (jsonArray.getJSONObject(i).optString("phone") == phone) {
                existingIndex = i
                break
            }
        }

        val skillsList = skills.split(",").map { it.trim() }.filter { it.isNotEmpty() }
        val skillsJsonArray = JSONArray()
        skillsList.forEach { skillsJsonArray.put(it) }

        val guruObj = JSONObject()
        guruObj.put("id", if (existingIndex >= 0) jsonArray.getJSONObject(existingIndex).getInt("id") else jsonArray.length() + 1)
        guruObj.put("name", name)
        guruObj.put("village", village)
        guruObj.put("street", street)
        guruObj.put("skills", skillsJsonArray)
        guruObj.put("qualification", qualification)
        guruObj.put("experience", qualification)
        guruObj.put("freeHours", freeHours)
        guruObj.put("phone", phone)
        guruObj.put("bio", bio)
        guruObj.put("image", "ic_guru_placeholder")
        guruObj.put("rating", 5.0)
        guruObj.put("studentsHelped", 0)
        guruObj.put("appreciationCount", 0)

        if (existingIndex >= 0) {
            jsonArray.put(existingIndex, guruObj)
        } else {
            jsonArray.put(guruObj)
        }

        JsonDataManager.saveToInternal(requireContext(), "gurus_data.json", jsonArray.toString())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
