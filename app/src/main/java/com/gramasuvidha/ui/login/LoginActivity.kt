package com.gramasuvidha.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import com.gramasuvidha.R
import com.gramasuvidha.databinding.ActivityLoginBinding
import com.gramasuvidha.ui.dashboard.DashboardActivity
import com.gramasuvidha.utils.BaseActivity
import com.gramasuvidha.utils.PrefsHelper

class LoginActivity : BaseActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnContinue.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            if (name.isEmpty()) {
                binding.tilName.error = getString(R.string.error_enter_name)
                return@setOnClickListener
            }
            binding.tilName.error = null
            PrefsHelper.saveUserName(this, name)
            PrefsHelper.setLoggedIn(this, true)
            startActivity(Intent(this, DashboardActivity::class.java))
            finish()
        }
    }
}
