package com.rafael.loginappavaliacao.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.rafael.loginappavaliacao.databinding.ActivityHomeBinding
import com.rafael.loginappavaliacao.ui.login.LoginActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recebe email do usuário (opcional)
        val userEmail = intent.getStringExtra("USER_EMAIL") ?: "aluno@email.com"
        binding.textViewEmail.text = userEmail

        setupListeners()
    }

    private fun setupListeners() {
        binding.buttonLogout.setOnClickListener {
            logout()
        }
    }

    private fun logout() {
        // Volta para a tela de login
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }
}