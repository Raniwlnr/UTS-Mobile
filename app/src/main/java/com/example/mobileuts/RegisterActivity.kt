package com.example.mobileuts

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)

            insets
        }
            val btnRegister = findViewById<Button>(R.id.btnRegister)
            val etNama = findViewById<EditText>(R.id.etNama)
            val etEmail = findViewById<EditText>(R.id.etEmail)
            val etPassword = findViewById<EditText>(R.id.etPassword)
            val etKonfirmasi = findViewById<EditText>(R.id.etKonfirmasi)

        btnRegister.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val konfirmasi = etKonfirmasi.text.toString().trim()

            var valid = true

            // VALIDASI KOSONG
            if (nama.isEmpty()) {
                etNama.error = "Harus diisi"
                valid = false
            }

            if (email.isEmpty()) {
                etEmail.error = "Harus diisi"
                valid = false
            }

            if (password.isEmpty()) {
                etPassword.error = "Harus diisi"
                valid = false
            }

            if (konfirmasi.isEmpty()) {
                etKonfirmasi.error = "Harus diisi"
                valid = false
            }

            // VALIDASI PASSWORD SAMA
            if (password != konfirmasi) {
                etKonfirmasi.error = "Password tidak sama"
                valid = false
            }

            // JIKA SEMUA VALID
            if (valid) {
                Toast.makeText(this, "Register berhasil", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            }
        }

        val tvLogin = findViewById<TextView>(R.id.tvLogin)

        tvLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
        }
    }
