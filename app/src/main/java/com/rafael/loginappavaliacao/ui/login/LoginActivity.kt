package com.rafael.loginappavaliacao.ui.login

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.rafael.loginappavaliacao.databinding.ActivityLoginBinding
import com.rafael.loginappavaliacao.ui.home.HomeActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    private val validEmail = "aluno@email.com"
    private val validPassword = "123456"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        setupTextWatchers()
    }

    private fun setupListeners() {
        binding.buttonLogin.setOnClickListener {
            if (validateAllFields()) {
                performLogin()
            }
        }

        binding.editTextEmail.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                validateEmail()
            }
        }

        binding.editTextPassword.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                validatePassword()
            }
        }
    }

    private fun setupTextWatchers() {
        binding.editTextEmail.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: android.text.Editable?) {
                updateLoginButtonState()
                clearEmailError()
            }
        })

        binding.editTextPassword.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: android.text.Editable?) {
                updateLoginButtonState()
                clearPasswordError()
            }
        })
    }

    private fun updateLoginButtonState() {
        val email = binding.editTextEmail.text.toString().trim()
        val password = binding.editTextPassword.text.toString().trim()

        val isFieldsFilled = email.isNotEmpty() && password.isNotEmpty()
        binding.buttonLogin.isEnabled = isFieldsFilled

        // CORREÇÃO: Use recursos diretamente sem 'R.'
        if (isFieldsFilled) {
            binding.buttonLogin.setBackgroundColor(
                getColor(com.rafael.loginappavaliacao.R.color.enabled_button)
            )
            binding.buttonLogin.setTextColor(
                getColor(com.rafael.loginappavaliacao.R.color.white)
            )
        } else {
            binding.buttonLogin.setBackgroundColor(
                getColor(com.rafael.loginappavaliacao.R.color.disabled_button)
            )
            binding.buttonLogin.setTextColor(
                getColor(com.rafael.loginappavaliacao.R.color.disabled_text_button)
            )
        }
    }

    private fun validateAllFields(): Boolean {
        val isEmailValid = validateEmail()
        val isPasswordValid = validatePassword()
        return isEmailValid && isPasswordValid
    }

    private fun validateEmail(): Boolean {
        val email = binding.editTextEmail.text.toString().trim()

        return when {
            email.isEmpty() -> {
                binding.textInputLayoutEmail.error = "Insira um e-mail válido"
                false
            }
            !email.contains("@") -> {
                binding.textInputLayoutEmail.error = "Insira um e-mail válido"
                false
            }
            else -> {
                binding.textInputLayoutEmail.error = null
                true
            }
        }
    }

    private fun validatePassword(): Boolean {
        val password = binding.editTextPassword.text.toString()

        return when {
            password.length < 6 -> {
                binding.textInputLayoutPassword.error = "A senha deve ter pelo menos 6 caracteres"
                false
            }
            else -> {
                binding.textInputLayoutPassword.error = null
                true
            }
        }
    }

    private fun clearEmailError() {
        if (binding.textInputLayoutEmail.error != null) {
            binding.textInputLayoutEmail.error = null
        }
    }

    private fun clearPasswordError() {
        if (binding.textInputLayoutPassword.error != null) {
            binding.textInputLayoutPassword.error = null
        }
    }

    private fun performLogin() {
        val email = binding.editTextEmail.text.toString().trim()
        val password = binding.editTextPassword.text.toString()

        if (email == validEmail && password == validPassword) {
            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("USER_EMAIL", email)
            startActivity(intent)
            finish()
        } else {
            showErrorMessage()
        }
    }

    private fun showErrorMessage() {
        Snackbar.make(
            binding.root,
            "E-mail ou senha inválidos",
            Snackbar.LENGTH_LONG
        ).apply {
            setBackgroundTint(
                getColor(com.rafael.loginappavaliacao.R.color.purple_500)
            )
            setTextColor(
                getColor(com.rafael.loginappavaliacao.R.color.white)
            )
            show()
        }
    }
}