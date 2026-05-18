package com.gramasuvidha.ui.splash

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import com.gramasuvidha.databinding.ActivitySplashBinding
import com.gramasuvidha.ui.login.LoginActivity
import com.gramasuvidha.ui.dashboard.DashboardActivity
import com.gramasuvidha.utils.BaseActivity
import com.gramasuvidha.utils.PrefsHelper

class SplashActivity : BaseActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        Handler(Looper.getMainLooper()).postDelayed({
            val intent = if (PrefsHelper.isLoggedIn(this)) {
                Intent(this, DashboardActivity::class.java)
            } else {
                Intent(this, LoginActivity::class.java)
            }
            startActivity(intent)
            finish()
        }, 2000)
    }
}
