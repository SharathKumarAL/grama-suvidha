package com.gramasuvidha.data.repository

import android.content.Context
import androidx.lifecycle.LiveData
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.gramasuvidha.data.local.dao.FeedbackDao
import com.gramasuvidha.data.local.dao.ProjectDao
import com.gramasuvidha.data.model.Feedback
import com.gramasuvidha.data.model.Project
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ProjectRepository(
    private val projectDao: ProjectDao,
    private val feedbackDao: FeedbackDao,
    private val context: Context
) {

    val allProjects: LiveData<List<Project>> = projectDao.getAllProjects()
    val totalCount: LiveData<Int> = projectDao.getTotalCount()
    val completedCount: LiveData<Int> = projectDao.getCompletedCount()
    val ongoingCount: LiveData<Int> = projectDao.getOngoingCount()

    fun getProjectById(id: Int): LiveData<Project> = projectDao.getProjectById(id)

    fun getFeedbackForProject(projectId: Int): LiveData<List<Feedback>> =
        feedbackDao.getFeedbackForProject(projectId)

    suspend fun saveFeedback(feedback: Feedback) {
        feedbackDao.insert(feedback)
    }

    suspend fun loadProjectsFromJson() {
        withContext(Dispatchers.IO) {
            val count = projectDao.getProjectCount()
            if (count == 0) {
                val jsonString = context.assets.open("projects.json")
                    .bufferedReader().use { it.readText() }
                val type = object : TypeToken<List<Project>>() {}.type
                val projects: List<Project> = Gson().fromJson(jsonString, type)
                projectDao.insertAll(projects)
            }
        }
    }
}
