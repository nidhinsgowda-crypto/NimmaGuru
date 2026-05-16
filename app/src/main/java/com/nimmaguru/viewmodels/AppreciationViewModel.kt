package com.nimmaguru.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.nimmaguru.models.Appreciation
import com.nimmaguru.models.Guru
import com.nimmaguru.utils.JsonDataManager
import org.json.JSONArray
import org.json.JSONObject

class AppreciationViewModel(application: Application) : AndroidViewModel(application) {

    private val _appreciations = MutableLiveData<List<Appreciation>>()
    val appreciations: LiveData<List<Appreciation>> = _appreciations

    private val _gurus = MutableLiveData<List<Guru>>()
    val gurus: LiveData<List<Guru>> = _gurus

    private val _postSuccess = MutableLiveData<Boolean>()
    val postSuccess: LiveData<Boolean> = _postSuccess

    init {
        loadData()
    }

    private fun loadData() {
        val context = getApplication<Application>()

        // Load appreciations
        val appJson = JsonDataManager.loadOrInitialize(
            context, "appreciations.json", "appreciations_data.json"
        )
        val appArray = JSONArray(appJson)
        val appreciationList = mutableListOf<Appreciation>()
        for (i in 0 until appArray.length()) {
            val obj = appArray.getJSONObject(i)
            appreciationList.add(
                Appreciation(
                    id = obj.getInt("id"),
                    guruId = obj.getInt("guruId"),
                    guruName = obj.getString("guruName"),
                    studentName = obj.getString("studentName"),
                    message = obj.getString("message"),
                    date = obj.getString("date"),
                    skill = obj.getString("skill")
                )
            )
        }
        _appreciations.value = appreciationList.sortedByDescending { it.date }

        // Load gurus for dropdown
        val guruJson = JsonDataManager.loadFromAssets(context, "gurus.json")
        val guruArray = JSONArray(guruJson)
        val guruList = mutableListOf<Guru>()
        for (i in 0 until guruArray.length()) {
            val obj = guruArray.getJSONObject(i)
            val skillsArray = obj.getJSONArray("skills")
            val skills = mutableListOf<String>()
            for (j in 0 until skillsArray.length()) {
                skills.add(skillsArray.getString(j))
            }
            guruList.add(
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
        _gurus.value = guruList
    }

    fun postAppreciation(guruId: Int, guruName: String, studentName: String, message: String, skill: String) {
        val context = getApplication<Application>()
        val currentList = _appreciations.value?.toMutableList() ?: mutableListOf()
        val newId = (currentList.maxOfOrNull { it.id } ?: 0) + 1

        val newAppreciation = Appreciation(
            id = newId,
            guruId = guruId,
            guruName = guruName,
            studentName = studentName,
            message = message,
            date = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault())
                .format(java.util.Date()),
            skill = skill
        )

        currentList.add(0, newAppreciation)
        _appreciations.value = currentList

        // Save to internal storage
        val jsonArray = JSONArray()
        for (app in currentList) {
            val obj = JSONObject()
            obj.put("id", app.id)
            obj.put("guruId", app.guruId)
            obj.put("guruName", app.guruName)
            obj.put("studentName", app.studentName)
            obj.put("message", app.message)
            obj.put("date", app.date)
            obj.put("skill", app.skill)
            jsonArray.put(obj)
        }
        JsonDataManager.saveToInternal(context, "appreciations_data.json", jsonArray.toString())
        _postSuccess.value = true
    }

    fun resetPostSuccess() {
        _postSuccess.value = false
    }
}
