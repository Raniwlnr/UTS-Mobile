package com.example.mobileuts

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class BillActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_bill)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val nama = intent.getStringExtra("nama")
        val tanggal = intent.getStringExtra("tanggal")
        val waktu = intent.getStringExtra("waktu")
        val alamat = intent.getStringExtra("alamat")
        val hp = intent.getStringExtra("hp")
        val paket = intent.getStringExtra("paket")
        val harga = intent.getStringExtra("harga")
        val metode = intent.getStringExtra("metode")

        // 🔹 Hubungkan ke View
        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvTanggal = findViewById<TextView>(R.id.tvTanggal)
        val tvWaktu = findViewById<TextView>(R.id.tvWaktu)
        val tvAlamat = findViewById<TextView>(R.id.tvAlamat)
        val tvHp = findViewById<TextView>(R.id.tvHp)
        val tvHarga = findViewById<TextView>(R.id.tvHarga)


        // 🔹 Tampilkan data
        tvNama.text = "Nama : $nama"
        tvTanggal.text = "Tanggal : $tanggal"
        tvWaktu.text = "Waktu : $waktu"
        tvAlamat.text = "Alamat : $alamat"
        tvHp.text = "No HP : $hp"
        tvHarga.text = "Harga : $harga"
    }
}