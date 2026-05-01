package com.example.mobileuts

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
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
        val tvPaket = findViewById<TextView>(R.id.tvPaket)
        val tvHarga = findViewById<TextView>(R.id.tvHarga)
        val tvMetode = findViewById<TextView>(R.id.tvMetode)
        val btnKonfirmasi = findViewById<Button>(R.id.btnKonfirmasi)

        // 🔹 Tampilkan data
        tvPaket.text = "Paket : $paket"
        tvHarga.text = "Harga : $harga"
        tvMetode.text = "Metode : $metode"

        // 🔹 Tombol konfirmasi
        btnKonfirmasi.setOnClickListener {

            val intentBill = Intent(this, BillActivity::class.java)

            intentBill.putExtra("nama", nama)
            intentBill.putExtra("tanggal", tanggal)
            intentBill.putExtra("waktu", waktu)
            intentBill.putExtra("alamat", alamat)
            intentBill.putExtra("hp", hp)
            intentBill.putExtra("paket", paket)
            intentBill.putExtra("harga", harga)
            intentBill.putExtra("metode", metode)

            startActivity(intentBill)
        }
    }
}

