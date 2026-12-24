package com.example.mengajiku

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mengajiku.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupMenuMateri()
        setupBottomNavigation()
    }

    private fun setupMenuMateri() {
        binding.btnHijaiyah.setOnClickListener { Toast.makeText(this, "Materi Huruf Hijaiyah", Toast.LENGTH_SHORT).show() }
        binding.btnHarakat.setOnClickListener { Toast.makeText(this, "Materi Harakat", Toast.LENGTH_SHORT).show() }
        binding.btnTajwid.setOnClickListener { Toast.makeText(this, "Materi Tajwid", Toast.LENGTH_SHORT).show() }
        binding.btnGharib.setOnClickListener { Toast.makeText(this, "Materi Ghorib", Toast.LENGTH_SHORT).show() }
        binding.btnContohAyat.setOnClickListener { Toast.makeText(this, "Contoh Ayat", Toast.LENGTH_SHORT).show() }
        binding.btnLatihan.setOnClickListener { Toast.makeText(this, "Kuis / Latihan", Toast.LENGTH_SHORT).show() }
    }

    private fun setupBottomNavigation() {
        binding.navBeranda.setOnClickListener {
            Toast.makeText(this, "Kamu sudah di Beranda", Toast.LENGTH_SHORT).show()
        }
        binding.navLatihan.setOnClickListener {
            Toast.makeText(this, "Pindah ke Menu Latihan", Toast.LENGTH_SHORT).show()
        }
        binding.navProfil.setOnClickListener {
            Toast.makeText(this, "Membuka Halaman Profil", Toast.LENGTH_SHORT).show()
            // (Kita belum butuh ProfileActivity untuk saat ini, jadi kita biarkan kosong dulu)
        }
    }
}