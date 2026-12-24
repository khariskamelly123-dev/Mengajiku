package com.example.mengajiku

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mengajiku.databinding.ActivityRegisterBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.FirebaseNetworkException

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        setupListeners()
    }

    private fun setupListeners() {
        // Aksi Tombol Daftar
        binding.btnRegister.setOnClickListener {
            val email = binding.etEmailRegister.text.toString().trim()
            val password = binding.etPasswordRegister.text.toString().trim()

            if (validasiInput(email, password)) {
                prosesDaftar(email, password)
            }
        }

        // Aksi Teks "Masuk"
        binding.btnMasuk.setOnClickListener {
            // Kembali ke halaman Login (hancurkan halaman register ini)
            finish()
        }
    }

    private fun validasiInput(email: String, password: String): Boolean {
        if (TextUtils.isEmpty(email)) {
            binding.etEmailRegister.error = "Email tidak boleh kosong"
            binding.etEmailRegister.requestFocus()
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmailRegister.error = "Format email tidak valid"
            binding.etEmailRegister.requestFocus()
            return false
        }
        if (TextUtils.isEmpty(password)) {
            binding.etPasswordRegister.error = "Password tidak boleh kosong"
            binding.etPasswordRegister.requestFocus()
            return false
        }
        if (password.length < 6) {
            binding.etPasswordRegister.error = "Password minimal 6 karakter"
            binding.etPasswordRegister.requestFocus()
            return false
        }
        return true
    }

    private fun prosesDaftar(email: String, password: String) {
        // Ubah tombol jadi loading
        binding.btnRegister.isEnabled = false
        binding.btnRegister.text = "Memproses..."

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                // Kembalikan tombol ke semula
                binding.btnRegister.isEnabled = true
                binding.btnRegister.text = "DAFTAR"

                if (task.isSuccessful) {
                    // PENDAFTARAN BERHASIL
                    Toast.makeText(this, "Pendaftaran Berhasil! Silakan Masuk.", Toast.LENGTH_LONG).show()

                    // Arahkan kembali ke halaman Login
                    val intent = Intent(this, LoginActivity::class.java)
                    // Bersihkan history activity agar tidak bisa back ke halaman register
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                } else {
                    // PENDAFTARAN GAGAL (Termasuk Cek Koneksi)
                    val errorMessage = when (task.exception) {
                        is FirebaseNetworkException -> "Gagal terhubung. Periksa koneksi internet kamu."
                        is FirebaseAuthUserCollisionException -> "Email ini sudah terdaftar. Silakan gunakan email lain."
                        is FirebaseAuthWeakPasswordException -> "Password terlalu lemah. Gunakan kombinasi huruf dan angka."
                        else -> "Pendaftaran gagal: ${task.exception?.message}"
                    }
                    Toast.makeText(this, errorMessage, Toast.LENGTH_LONG).show()
                }
            }
    }
}