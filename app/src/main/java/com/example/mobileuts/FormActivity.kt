package com.example.mobileuts

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.*

class FormActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_form)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }

        // === AMBIL DATA DARI HOME ===
        val layanan = intent.getStringExtra("layanan")

        // === KOMPONEN ===
        val etNama = findViewById<EditText>(R.id.etNama)
        val etTanggal = findViewById<EditText>(R.id.etTanggal)
        val etWaktu = findViewById<EditText>(R.id.etWaktu)
        val etAlamat = findViewById<EditText>(R.id.etAlamat)
        val etHp = findViewById<EditText>(R.id.etHp)
        val etHarga = findViewById<EditText>(R.id.etHarga)
        val spinner = findViewById<Spinner>(R.id.spinnerPembayaran)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        // === LOGIKA PAKET & HARGA ===
        val namaPaket = when (layanan) {
            "wedding" -> "MakeUp Wedding"
            "wisuda" -> "MakeUp Wisuda"
            "lamaran" -> "MakeUp Lamaran"
            else -> "-"
        }

        val harga = when (layanan) {
            "wedding" -> 35000000
            "wisuda" -> 1000000
            "lamaran" -> 10000000
            else -> 0
        }

        val hargaFormat = "Rp %,d".format(harga).replace(',', '.')
        etHarga.setText(hargaFormat)


        // === SPINNER ===
        val metode = arrayOf("Pilih Metode", "Transfer", "Cash")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, metode)
        spinner.adapter = adapter

        // === DATE PICKER ===
        etTanggal.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(this,
                { _, y, m, d ->
                    etTanggal.setText("$d/${m + 1}/$y")
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        // === TIME PICKER ===
        etWaktu.setOnClickListener {
            val cal = Calendar.getInstance()
            TimePickerDialog(this,
                { _, h, m ->
                    etWaktu.setText(String.format("%02d:%02d", h, m))
                },
                cal.get(Calendar.HOUR_OF_DAY),
                cal.get(Calendar.MINUTE),
                true
            ).show()
        }

        // === SUBMIT ===
        btnSubmit.setOnClickListener {

            val nama = etNama.text.toString().trim()
            val tanggal = etTanggal.text.toString().trim()
            val waktu = etWaktu.text.toString().trim()
            val alamat = etAlamat.text.toString().trim()
            val hp = etHp.text.toString().trim()
            val metodeBayar = spinner.selectedItem.toString()

            var valid = true

            if (nama.isEmpty() || tanggal.isEmpty() || waktu.isEmpty()
                || alamat.isEmpty() || hp.isEmpty()
                || metodeBayar == "Pilih Metode") {

                Toast.makeText(this, "Lengkapi semua data!", Toast.LENGTH_SHORT).show()

            } else {
                if (metodeBayar == "Transfer") {
                    // ke Payment dulu
                    intent = Intent(this, PaymentActivity::class.java)
                } else {
                    // langsung ke Bill
                    intent = Intent(this, BillActivity::class.java)
                }

                // 🔥 kirim semua data
                intent.putExtra("nama", nama)
                intent.putExtra("tanggal", tanggal)
                intent.putExtra("waktu", waktu)
                intent.putExtra("alamat", alamat)
                intent.putExtra("hp", hp)
                intent.putExtra("paket", namaPaket)
                intent.putExtra("harga", hargaFormat)
                intent.putExtra("metode", metodeBayar)

                startActivity(intent)
            }
        }
    }
}