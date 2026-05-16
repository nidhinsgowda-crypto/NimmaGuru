package com.nimmaguru.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.nimmaguru.models.Guru
import com.nimmaguru.utils.JsonDataManager
import org.json.JSONArray

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val _topGurus = MutableLiveData<List<Guru>>()
    val topGurus: LiveData<List<Guru>> = _topGurus

    private val _totalGurus = MutableLiveData<Int>()
    val totalGurus: LiveData<Int> = _totalGurus

    private val _totalStudents = MutableLiveData<Int>()
    val totalStudents: LiveData<Int> = _totalStudents

    init {
        loadData()
    }

    private fun loadData() {
        val context = getApplication<Application>()
        val json = JsonDataManager.loadFromAssets(context, "gurus.json")
        val jsonArray = JSONArray(json)
        val gurus = mutableListOf<Guru>()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            val skillsArray = obj.getJSONArray("skills")
            val skills = mutableListOf<String>()
            for (j in 0 until skillsArray.length()) {
                skills.add(skillsArray.getString(j))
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

        _totalGurus.value = gurus.size
        _totalStudents.value = gurus.sumOf { it.studentsHelped }
        _topGurus.value = gurus.sortedByDescending { it.appreciationCount }.take(3)
    }
}
