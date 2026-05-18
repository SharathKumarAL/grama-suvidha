package com.gramasuvidha.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "feedbacks")
data class Feedback(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val projectId: Int,
    val rating: Float,
    val comment: String,
    val isIssueReported: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
