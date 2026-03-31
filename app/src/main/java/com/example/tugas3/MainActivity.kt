package com.example.tugas3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputNama = findViewById<EditText>(R.id.inputNama)
        val inputNim = findViewById<EditText>(R.id.inputNim)
        val inputProdi = findViewById<EditText>(R.id.inputProdi)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnRegister.setOnClickListener {
            val nama = inputNama.text.toString().trim()
            val nim = inputNim.text.toString().trim()
            val prodi = inputProdi.text.toString().trim()

            if (nama.isNotEmpty() && nim.isNotEmpty() && prodi.isNotEmpty()) {
                val user = User(nama, nim, prodi)
                val intent = Intent(this@MainActivity, ProfileActivity::class.java)
                intent.putExtra("EXTRA_USER", user)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Harap isi semua data pendaftaran!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}