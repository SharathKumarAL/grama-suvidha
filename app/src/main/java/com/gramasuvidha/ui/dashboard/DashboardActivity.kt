package com.gramasuvidha.ui.dashboard

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import com.gramasuvidha.R
import com.gramasuvidha.data.local.database.AppDatabase
import com.gramasuvidha.data.repository.ProjectRepository
import com.gramasuvidha.databinding.ActivityDashboardBinding
import com.gramasuvidha.ui.project.ProjectListActivity
import com.gramasuvidha.utils.BaseActivity
import com.gramasuvidha.utils.Constants
import com.gramasuvidha.utils.LocaleHelper
import com.gramasuvidha.utils.PrefsHelper
import com.gramasuvidha.viewmodel.ProjectViewModel
import com.gramasuvidha.viewmodel.ViewModelFactory

class DashboardActivity : BaseActivity() {

    private lateinit var binding: ActivityDashboardBinding

    private val viewModel: ProjectViewModel by viewModels {
        val db = AppDatabase.getDatabase(this)
        ViewModelFactory(ProjectRepository(db.projectDao(), db.feedbackDao(), this))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        loadData()
        observeData()
        setupClickListeners()
    }

    private fun setupUI() {
        val userName = PrefsHelper.getUserName(this)
        binding.tvWelcome.text = getString(R.string.welcome_user, userName)
        binding.tvVillageName.text = Constants.VILLAGE_NAME
        updateLanguageButton()
    }

    private fun loadData() {
        viewModel.loadProjectsFromJson()
    }

    private fun observeData() {
        viewModel.totalCount.observe(this) { count ->
            binding.tvTotalProjects.text = count?.toString() ?: "0"
        }
        viewModel.completedCount.observe(this) { count ->
            binding.tvCompletedProjects.text = count?.toString() ?: "0"
        }
        viewModel.ongoingCount.observe(this) { count ->
            binding.tvOngoingProjects.text = count?.toString() ?: "0"
        }
    }

    private fun setupClickListeners() {
        binding.btnViewProjects.setOnClickListener {
            startActivity(Intent(this, ProjectListActivity::class.java))
        }

        binding.btnChangeLanguage.setOnClickListener {
            toggleLanguage()
        }
    }

    private fun toggleLanguage() {
        val currentLang = LocaleHelper.getLanguage(this)
        val newLang = if (currentLang == LocaleHelper.LANG_ENGLISH) {
            LocaleHelper.LANG_KANNADA
        } else {
            LocaleHelper.LANG_ENGLISH
        }
        LocaleHelper.setLocale(this, newLang)
        recreate()
    }

    private fun updateLanguageButton() {
        val currentLang = LocaleHelper.getLanguage(this)
        binding.btnChangeLanguage.text = if (currentLang == LocaleHelper.LANG_ENGLISH) {
            getString(R.string.switch_to_kannada)
        } else {
            getString(R.string.switch_to_english)
        }
    }
}
