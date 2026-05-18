package com.gramasuvidha.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "projects")
data class Project(
    @PrimaryKey
    val id: Int,
    val name: String,
    val description: String,
    val budget: String,
    val status: String,
    val progress: Int,
    val startDate: String,
    val endDate: String,
    val villageName: String = "Hosakere Gram Panchayat",
    val beforeImageUrl: String = "",
    val afterImageUrl: String = ""
)
