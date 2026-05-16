package com.nimmaguru.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.nimmaguru.models.Session
import com.nimmaguru.utils.JsonDataManager
import org.json.JSONArray

class CalendarViewModel(application: Application) : AndroidViewModel(application) {

    private val _allSessions = MutableLiveData<List<Session>>()
    private val _filteredSessions = MutableLiveData<List<Session>>()
    val filteredSessions: LiveData<List<Session>> = _filteredSessions

    private val _selectedDate = MutableLiveData<String>("")
    val selectedDate: LiveData<String> = _selectedDate

    private val _availableDates = MutableLiveData<List<String>>()
    val availableDates: LiveData<List<String>> = _availableDates

    init {
        loadSessions()
    }

    private fun loadSessions() {
        val context = getApplication<Application>()
        val json = JsonDataManager.loadFromAssets(context, "sessions.json")
        val jsonArray = JSONArray(json)
        val sessions = mutableListOf<Session>()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            sessions.add(
                Session(
                    id = obj.getInt("id"),
                    guruId = obj.getInt("guruId"),
                    guruName = obj.getString("guruName"),
                    subject = obj.getString("subject"),
                    date = obj.getString("date"),
                    time = obj.getString("time"),
                    venue = obj.getString("venue"),
                    description = obj.getString("description"),
                    maxStudents = obj.getInt("maxStudents"),
                    enrolledStudents = obj.getInt("enrolledStudents")
                )
            )
        }

        _allSessions.value = sessions
        _filteredSessions.value = sessions
        _availableDates.value = sessions.map { it.date }.distinct().sorted()
    }

    fun filterByDate(date: String) {
        _selectedDate.value = date
        val all = _allSessions.value ?: return
        _filteredSessions.value = if (date.isEmpty()) {
            all
        } else {
            all.filter { it.date == date }
        }
    }
}
