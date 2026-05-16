package com.nimmaguru.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.nimmaguru.models.Guru
import com.nimmaguru.utils.JsonDataManager
import org.json.JSONArray

class SearchViewModel(application: Application) : AndroidViewModel(application) {

    private val _allGurus = MutableLiveData<List<Guru>>()
    private val _filteredGurus = MutableLiveData<List<Guru>>()
    val filteredGurus: LiveData<List<Guru>> = _filteredGurus

    private val _allSkills = MutableLiveData<List<String>>()
    val allSkills: LiveData<List<String>> = _allSkills

    private val _selectedSkills = MutableLiveData<Set<String>>(emptySet())
    val selectedSkills: LiveData<Set<String>> = _selectedSkills

    private var searchQuery = ""

    init {
        loadGurus()
    }

    private fun loadGurus() {
        val context = getApplication<Application>()
        val json = JsonDataManager.loadFromAssets(context, "gurus.json")
        val jsonArray = JSONArray(json)
        val gurus = mutableListOf<Guru>()
        val skillsSet = mutableSetOf<String>()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            val skillsArray = obj.getJSONArray("skills")
            val skills = mutableListOf<String>()
            for (j in 0 until skillsArray.length()) {
                val skill = skillsArray.getString(j)
                skills.add(skill)
                skillsSet.add(skill)
            }
            gurus.add(
                Guru(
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
            )
        }

        _allGurus.value = gurus
        _allSkills.value = skillsSet.sorted()
        _filteredGurus.value = gurus
    }

    fun search(query: String) {
        searchQuery = query.lowercase()
        applyFilters()
    }

    fun toggleSkill(skill: String) {
        val current = _selectedSkills.value?.toMutableSet() ?: mutableSetOf()
        if (current.contains(skill)) {
            current.remove(skill)
        } else {
            current.add(skill)
        }
        _selectedSkills.value = current
        applyFilters()
    }

    private fun applyFilters() {
        val all = _allGurus.value ?: return
        val selected = _selectedSkills.value ?: emptySet()

        _filteredGurus.value = all.filter { guru ->
            val matchesQuery = searchQuery.isEmpty() ||
                    guru.name.lowercase().contains(searchQuery) ||
                    guru.village.lowercase().contains(searchQuery) ||
                    guru.street.lowercase().contains(searchQuery) ||
                    guru.skills.any { it.lowercase().contains(searchQuery) }

            val matchesSkills = selected.isEmpty() ||
                    guru.skills.any { it in selected }

            matchesQuery && matchesSkills
        }
    }
}
