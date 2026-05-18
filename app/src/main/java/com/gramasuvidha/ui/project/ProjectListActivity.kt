package com.gramasuvidha.ui.project

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.gramasuvidha.R
import com.gramasuvidha.data.local.database.AppDatabase
import com.gramasuvidha.data.repository.ProjectRepository
import com.gramasuvidha.databinding.ActivityProjectListBinding
import com.gramasuvidha.utils.BaseActivity
import com.gramasuvidha.utils.Constants
import com.gramasuvidha.viewmodel.ProjectViewModel
import com.gramasuvidha.viewmodel.ViewModelFactory

class ProjectListActivity : BaseActivity() {

    private lateinit var binding: ActivityProjectListBinding
    private lateinit var adapter: ProjectAdapter

    private val viewModel: ProjectViewModel by viewModels {
        val db = AppDatabase.getDatabase(this)
        ViewModelFactory(ProjectRepository(db.projectDao(), db.feedbackDao(), this))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProjectListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        observeProjects()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.title_projects)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    private fun setupRecyclerView() {
        adapter = ProjectAdapter { project ->
            val intent = Intent(this, ProjectDetailActivity::class.java)
            intent.putExtra(Constants.EXTRA_PROJECT_ID, project.id)
            startActivity(intent)
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observeProjects() {
        viewModel.allProjects.observe(this) { projects ->
            adapter.submitList(projects)
            binding.tvEmpty.visibility = if (projects.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
        }
    }
}
