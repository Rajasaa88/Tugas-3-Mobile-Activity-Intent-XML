package com.example.tugas3

import android.os.Build
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val tvHasilNama = findViewById<TextView>(R.id.tvHasilNama)
        val tvHasilNim = findViewById<TextView>(R.id.tvHasilNim)
        val tvHasilProdi = findViewById<TextView>(R.id.tvHasilProdi)

        val user = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("EXTRA_USER", User::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<User>("EXTRA_USER")
        }

        if (user != null) {
            tvHasilNama.text = user.nama
            tvHasilNim.text = user.nim
            tvHasilProdi.text = user.prodi
        }
    }
}