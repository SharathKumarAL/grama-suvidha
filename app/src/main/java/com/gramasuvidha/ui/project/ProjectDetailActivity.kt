package com.gramasuvidha.ui.project

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import coil.load
import coil.transform.RoundedCornersTransformation
import com.gramasuvidha.R
import com.gramasuvidha.data.local.database.AppDatabase
import com.gramasuvidha.data.repository.ProjectRepository
import com.gramasuvidha.databinding.ActivityProjectDetailBinding
import com.gramasuvidha.utils.BaseActivity
import com.gramasuvidha.utils.Constants
import com.gramasuvidha.viewmodel.ProjectViewModel
import com.gramasuvidha.viewmodel.ViewModelFactory

class ProjectDetailActivity : BaseActivity() {

    private lateinit var binding: ActivityProjectDetailBinding
    private var projectId: Int = -1

    private val viewModel: ProjectViewModel by viewModels {
        val db = AppDatabase.getDatabase(this)
        ViewModelFactory(ProjectRepository(db.projectDao(), db.feedbackDao(), this))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProjectDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        projectId = intent.getIntExtra(Constants.EXTRA_PROJECT_ID, -1)

        setupToolbar()
        observeProject()
        setupFeedback()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.title_project_details)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    private fun observeProject() {
        if (projectId == -1) {
            finish()
            return
        }
        viewModel.getProjectById(projectId).observe(this) { project ->
            project?.let {
                binding.tvProjectTitle.text = it.name
                binding.tvDescription.text = it.description
                binding.tvBudget.text = getString(R.string.budget_format, it.budget)
                binding.tvStartDate.text = getString(R.string.start_date_format, it.startDate)
                binding.tvEndDate.text = getString(R.string.end_date_format, it.endDate)
                binding.tvStatus.text = it.status
                binding.progressBar.progress = it.progress
                binding.tvProgressPercent.text = "${it.progress}%"

                val statusColor = when (it.status) {
                    Constants.STATUS_COMPLETED -> getColor(R.color.status_completed_text)
                    Constants.STATUS_IN_PROGRESS -> getColor(R.color.status_ongoing_text)
                    else -> getColor(R.color.status_not_started_text)
                }
                binding.tvStatus.setTextColor(statusColor)

                // Load Before/After images using Coil
                if (it.beforeImageUrl.isNotEmpty()) {
                    binding.imgBefore.load(it.beforeImageUrl) {
                        crossfade(true)
                        placeholder(R.drawable.placeholder_before)
                        error(R.drawable.placeholder_before)
                        transformations(RoundedCornersTransformation(8f))
                    }
                }
                if (it.afterImageUrl.isNotEmpty()) {
                    binding.imgAfter.load(it.afterImageUrl) {
                        crossfade(true)
                        placeholder(R.drawable.placeholder_after)
                        error(R.drawable.placeholder_after)
                        transformations(RoundedCornersTransformation(8f))
                    }
                }
            }
        }
    }

    private fun setupFeedback() {
        binding.btnReportIssue.setOnClickListener {
            val isChecked = !binding.btnReportIssue.isSelected
            binding.btnReportIssue.isSelected = isChecked
            binding.btnReportIssue.text = if (isChecked) {
                getString(R.string.issue_reported)
            } else {
                getString(R.string.report_issue)
            }
        }

        binding.btnSubmitFeedback.setOnClickListener {
            val rating = binding.ratingBar.rating
            val comment = binding.etComment.text.toString().trim()
            val isIssueReported = binding.btnReportIssue.isSelected

            if (rating == 0f) {
                Toast.makeText(this, getString(R.string.error_select_rating), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.saveFeedback(projectId, rating, comment, isIssueReported)
        }

        viewModel.feedbackSaved.observe(this) { saved ->
            if (saved) {
                Toast.makeText(this, getString(R.string.feedback_saved), Toast.LENGTH_SHORT).show()
                binding.ratingBar.rating = 0f
                binding.etComment.text?.clear()
                binding.btnReportIssue.isSelected = false
                binding.btnReportIssue.text = getString(R.string.report_issue)
                viewModel.resetFeedbackSaved()
            }
        }
    }
}
