package com.example.mengajiku // Pastikan package ini sesuai dengan lokasi file kamu

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mengajiku.databinding.ActivityLoginBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.FirebaseNetworkException

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        setupListeners()
    }

    private fun setupListeners() {
        binding.btnLogin.setOnClickListener {
            val email = binding.etLogin.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (validasiInput(email, password)) {
                prosesLogin(email, password)
            }
        }

        binding.btnDaftarAkun.setOnClickListener {
            // TODO: Pindah ke RegisterActivity nanti
            Toast.makeText(this, "Tombol Daftar diklik", Toast.LENGTH_SHORT).show()
        }
    }

    private fun validasiInput(email: String, password: String): Boolean {
        if (TextUtils.isEmpty(email)) {
            binding.etLogin.error = "Email tidak boleh kosong"
            binding.etLogin.requestFocus()
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etLogin.error = "Format email tidak valid"
            binding.etLogin.requestFocus()
            return false
        }
        if (TextUtils.isEmpty(password)) {
            binding.etPassword.error = "Password tidak boleh kosong"
            binding.etPassword.requestFocus()
            return false
        }
        return true
    }

    private fun prosesLogin(email: String, password: String) {
        binding.btnLogin.isEnabled = false
        binding.btnLogin.text = "Memuat..."

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                binding.btnLogin.isEnabled = true
                binding.btnLogin.text = "MASUK"

                if (task.isSuccessful) {
                    Toast.makeText(this, "Login berhasil!", Toast.LENGTH_SHORT).show()
                    // TODO: startActivity(Intent(this, HomeActivity::class.java))
                } else {
                    val errorMessage = when (task.exception) {
                        is FirebaseAuthInvalidUserException -> "Akun tidak ditemukan."
                        is FirebaseAuthInvalidCredentialsException -> "Password salah."
                        is FirebaseNetworkException -> "Tidak ada koneksi internet."
                        else -> "Login gagal: ${task.exception?.message}"
                    }
                    Toast.makeText(this, errorMessage, Toast.LENGTH_LONG).show()
                }
            }
    }
}