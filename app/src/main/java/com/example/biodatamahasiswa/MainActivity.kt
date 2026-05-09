package com.example.biodatamahasiswa

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Hubungkan variabel dengan ID yang ada di XML tadi
        val etNama = findViewById<EditText>(R.id.etNama)
        val etNIM = findViewById<EditText>(R.id.etNIM)
        val etAngkatan = findViewById<EditText>(R.id.etAngkatan)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        val tvOutput = findViewById<TextView>(R.id.tvOutput)

        // 2. Pasang perintah saat tombol diklik
        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString()
            val nim = etNIM.text.toString()
            val angkatan = etAngkatan.text.toString()

            // Cek apakah kolom sudah diisi semua
            if (nama.isNotEmpty() && nim.isNotEmpty() && angkatan.isNotEmpty()) {
                val hasil = "BIODATA BERHASIL DISIMPAN\n\n" +
                        "Nama : $nama\n" +
                        "NIM  : $nim\n" +
                        "Angkatan : $angkatan"

                tvOutput.text = hasil
                tvOutput.visibility = View.VISIBLE // Memunculkan TextView yang tadinya sembunyi
            } else {
                etNama.error = "Harap isi semua data!"
            }
        }
    }
}