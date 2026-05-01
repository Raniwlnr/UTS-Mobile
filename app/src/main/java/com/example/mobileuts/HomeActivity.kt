package com.example.mobileuts

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val recycler = findViewById<RecyclerView>(R.id.recyclerPaket)

        // 🔹 DATA PAKET
        val list = listOf(
            Layanan("MakeUp Wedding", R.drawable.nikah, "wedding"),
            Layanan("MakeUp Wisuda", R.drawable.wisuda, "wisuda"),
            Layanan("MakeUp Lamaran", R.drawable.lamaran, "lamaran")
        )

        // 🔹 SET ADAPTER
        val adapter = PaketAdapter(list) { paket ->

            val intent = Intent(this, FormActivity::class.java)
            intent.putExtra("layanan", paket.layanan)
            startActivity(intent)

        }

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter
    }
}
