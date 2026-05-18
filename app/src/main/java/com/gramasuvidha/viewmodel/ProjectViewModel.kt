package com.gramasuvidha.viewmodel

import androidx.lifecycle.*
import com.gramasuvidha.data.model.Feedback
import com.gramasuvidha.data.model.Project
import com.gramasuvidha.data.repository.ProjectRepository
import kotlinx.coroutines.launch

class ProjectViewModel(private val repository: ProjectRepository) : ViewModel() {

    val allProjects: LiveData<List<Project>> = repository.allProjects
    val totalCount: LiveData<Int> = repository.totalCount
    val completedCount: LiveData<Int> = repository.completedCount
    val ongoingCount: LiveData<Int> = repository.ongoingCount

    private val _feedbackSaved = MutableLiveData<Boolean>()
    val feedbackSaved: LiveData<Boolean> = _feedbackSaved

    private val _dataLoaded = MutableLiveData<Boolean>()
    val dataLoaded: LiveData<Boolean> = _dataLoaded

    fun getProjectById(id: Int): LiveData<Project> = repository.getProjectById(id)

    fun getFeedbackForProject(projectId: Int) = repository.getFeedbackForProject(projectId)

    fun loadProjectsFromJson() {
        viewModelScope.launch {
            try {
                repository.loadProjectsFromJson()
                _dataLoaded.postValue(true)
            } catch (e: Exception) {
                _dataLoaded.postValue(false)
            }
        }
    }

    fun saveFeedback(projectId: Int, rating: Float, comment: String, isIssueReported: Boolean) {
        viewModelScope.launch {
            val feedback = Feedback(
                projectId = projectId,
                rating = rating,
                comment = comment,
                isIssueReported = isIssueReported
            )
            repository.saveFeedback(feedback)
            _feedbackSaved.postValue(true)
        }
    }

    fun resetFeedbackSaved() {
        _feedbackSaved.value = false
    }
}
