package com.nimmaguru.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.chip.Chip
import com.nimmaguru.R
import com.nimmaguru.databinding.FragmentGuruDetailBinding
import com.nimmaguru.models.Guru
import com.nimmaguru.utils.JsonDataManager
import org.json.JSONArray

class GuruDetailFragment : Fragment() {

    private var _binding: FragmentGuruDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGuruDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val guruId = arguments?.getInt("guruId", 0) ?: 0
        val guru = loadGuru(guruId)

        guru?.let { g ->
            binding.tvDetailName.text = g.name
            binding.tvDetailQualification.text = g.qualification
            binding.ratingDetail.rating = g.rating
            binding.tvDetailStudents.text = g.studentsHelped.toString()
            binding.tvDetailAppreciations.text = g.appreciationCount.toString()
            binding.tvDetailBio.text = g.bio
            binding.tvDetailExperience.text = "Experience: ${g.experience}"
            binding.tvDetailFreeHours.text = g.freeHours
            binding.tvDetailLocation.text = "${g.street}, ${g.village}"
            binding.tvDetailPhone.text = g.phone

            // Skills chips
            binding.chipGroupDetailSkills.removeAllViews()
            g.skills.forEach { skill ->
                val chip = Chip(requireContext())
                chip.text = skill
                chip.isClickable = false
                chip.setChipBackgroundColorResource(R.color.chip_skill_bg)
                chip.setTextColor(requireContext().getColor(R.color.chip_skill_text))
                binding.chipGroupDetailSkills.addView(chip)
            }

            // Avatar
            val resId = requireContext().resources.getIdentifier(
                g.image, "drawable", requireContext().packageName
            )
            if (resId != 0) {
                binding.ivDetailAvatar.setImageResource(resId)
            } else {
                binding.ivDetailAvatar.setImageResource(R.drawable.ic_guru_placeholder)
            }
        }
    }

    private fun loadGuru(guruId: Int): Guru? {
        val json = JsonDataManager.loadFromAssets(requireContext(), "gurus.json")
        val jsonArray = JSONArray(json)
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            if (obj.getInt("id") == guruId) {
                val skillsArray = obj.getJSONArray("skills")
                val skills = mutableListOf<String>()
                for (j in 0 until skillsArray.length()) {
                    skills.add(skillsArray.getString(j))
                }
                return Guru(
                    id = obj.getInt("id"),
                    name = obj.getString("name"),
                    village = obj.getString("village"),
                    street = obj.getString("street"),
                    skills = skills,
                    qualification = obj.getString("qualification"),
                    experience = obj.getString("experience"),
                    freeHours = obj.getString("freeHours"),
                    phone = obj.getString("phone"),
                    bio = obj.getString("bio"),
                    image = obj.getString("image"),
                    rating = obj.getDouble("rating").toFloat(),
                    studentsHelped = obj.getInt("studentsHelped"),
                    appreciationCount = obj.getInt("appreciationCount")
                )
            }
        }
        return null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
