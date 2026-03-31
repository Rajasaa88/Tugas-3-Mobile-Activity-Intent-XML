package com.example.tugas3

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputNama = findViewById<EditText>(R.id.inputNama)
        val inputNim = findViewById<EditText>(R.id.inputNim)
        val spinnerProdi = findViewById<Spinner>(R.id.spinnerProdi)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val cbGaming = findViewById<CheckBox>(R.id.cbGaming)
        val cbTontonFilm = findViewById<CheckBox>(R.id.cbTontonFilm)
        val cbMusik = findViewById<CheckBox>(R.id.cbMusik)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        val daftarProdi = arrayOf("Teknik Informatika", "Sistem Informasi", "Teknik Elektro", "Teknik Sipil")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, daftarProdi)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerProdi.adapter = adapter

        btnRegister.setOnClickListener {
            val nama = inputNama.text.toString().trim()
            val nim = inputNim.text.toString().trim()
            val prodi = spinnerProdi.selectedItem.toString()

            val selectedGenderId = rgGender.checkedRadioButtonId
            val gender = if (selectedGenderId != -1) {
                findViewById<RadioButton>(selectedGenderId).text.toString()
            } else ""

            val hobiList = mutableListOf<String>()
            if (cbGaming.isChecked) hobiList.add("Gaming")
            if (cbTontonFilm.isChecked) hobiList.add("Menonton Film")
            if (cbMusik.isChecked) hobiList.add("Mendengarkan Musik")
            val hobi = hobiList.joinToString(", ")

            if (nama.isNotEmpty() && nim.isNotEmpty() && gender.isNotEmpty() && hobiList.isNotEmpty()) {
                val user = User(nama, nim, prodi, gender, hobi)
                val intent = Intent(this@MainActivity, ProfileActivity::class.java)
                intent.putExtra("EXTRA_USER", user)
                startActivity(intent)
            } else if (hobiList.isEmpty()) {
                Toast.makeText(this, "Harap pilih minimal satu hobi!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Harap lengkapi semua data pendaftaran!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}