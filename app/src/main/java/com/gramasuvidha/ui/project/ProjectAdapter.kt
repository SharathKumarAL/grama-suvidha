package com.gramasuvidha.ui.project

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.gramasuvidha.R
import com.gramasuvidha.data.model.Project
import com.gramasuvidha.databinding.ItemProjectBinding
import com.gramasuvidha.utils.Constants

class ProjectAdapter(
    private val onItemClick: (Project) -> Unit
) : ListAdapter<Project, ProjectAdapter.ProjectViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProjectViewHolder {
        val binding = ItemProjectBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProjectViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProjectViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ProjectViewHolder(private val binding: ItemProjectBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(project: Project) {
            binding.tvProjectName.text = project.name
            binding.tvStatus.text = project.status
            binding.progressBar.progress = project.progress
            binding.tvProgress.text = "${project.progress}%"

            val context = binding.root.context
            val (bgColor, textColor) = when (project.status) {
                Constants.STATUS_COMPLETED -> Pair(
                    ContextCompat.getColor(context, R.color.status_completed_bg),
                    ContextCompat.getColor(context, R.color.status_completed_text)
                )
                Constants.STATUS_IN_PROGRESS -> Pair(
                    ContextCompat.getColor(context, R.color.status_ongoing_bg),
                    ContextCompat.getColor(context, R.color.status_ongoing_text)
                )
                else -> Pair(
                    ContextCompat.getColor(context, R.color.status_not_started_bg),
                    ContextCompat.getColor(context, R.color.status_not_started_text)
                )
            }
            binding.tvStatus.setBackgroundColor(bgColor)
            binding.tvStatus.setTextColor(textColor)

            binding.root.setOnClickListener { onItemClick(project) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Project>() {
        override fun areItemsTheSame(oldItem: Project, newItem: Project) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Project, newItem: Project) = oldItem == newItem
    }
}
