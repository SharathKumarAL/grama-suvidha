package com.gramasuvidha.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.gramasuvidha.data.model.Feedback

@Dao
interface FeedbackDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(feedback: Feedback)

    @Query("SELECT * FROM feedbacks WHERE projectId = :projectId ORDER BY timestamp DESC")
    fun getFeedbackForProject(projectId: Int): LiveData<List<Feedback>>

    @Query("SELECT * FROM feedbacks ORDER BY timestamp DESC")
    fun getAllFeedbacks(): LiveData<List<Feedback>>
}
