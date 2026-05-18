package com.gramasuvidha.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.gramasuvidha.data.model.Project

@Dao
interface ProjectDao {

    @Query("SELECT * FROM projects ORDER BY id ASC")
    fun getAllProjects(): LiveData<List<Project>>

    @Query("SELECT * FROM projects WHERE id = :projectId")
    fun getProjectById(projectId: Int): LiveData<Project>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(projects: List<Project>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(project: Project)

    @Query("SELECT COUNT(*) FROM projects")
    suspend fun getProjectCount(): Int

    @Query("SELECT COUNT(*) FROM projects WHERE status = 'Completed'")
    fun getCompletedCount(): LiveData<Int>

    @Query("SELECT COUNT(*) FROM projects WHERE status = 'In Progress'")
    fun getOngoingCount(): LiveData<Int>

    @Query("SELECT COUNT(*) FROM projects")
    fun getTotalCount(): LiveData<Int>
}
