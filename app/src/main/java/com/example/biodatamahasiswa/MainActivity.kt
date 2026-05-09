package com.example.biodatamahasiswa

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.biodatamahasiswa.R

class MainActivity : AppCompatActivity() {

    // 1. Deklarasikan variabel untuk setiap komponen UI
    private lateinit var etNama: EditText
    private lateinit var etNIM: EditText
    private lateinit var etAngkatan: EditText
    private lateinit var btnSimpan: Button
    private lateinit var tvOutput: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 2. Hubungkan variabel dengan komponen di XML
        etNama = findViewById(R.id.etNama)
        etNIM = findViewById(R.id.etNIM)
        etAngkatan = findViewById(R.id.etAngkatan)
        btnSimpan = findViewById(R.id.btnSimpan)
        tvOutput = findViewById(R.id.tvOutput)

        // 3. Atur aksi saat tombol SIMPAN diklik
        btnSimpan.setOnClickListener {
            simpanBiodata()
        }
    }

    // 4. Fungsi untuk menyimpan dan menampilkan biodata
    private fun simpanBiodata() {
        // Ambil teks dari masing-masing EditText
        val nama = etNama.text.toString().trim()
        val nim = etNIM.text.toString().trim()
        val angkatan = etAngkatan.text.toString().trim()

        // Validasi sederhana: pastikan tidak ada yang kosong
        if (nama.isEmpty() || nim.isEmpty() || angkatan.isEmpty()) {
            tvOutput.text = "⚠️ Semua field harus diisi!"
            tvOutput.visibility = View.VISIBLE
            return
        }

        // Format teks output
        val outputText = """
            ✅ BIODATA BERHASIL DISIMPAN
            
            Nama      : $nama
            NIM       : $nim
            Angkatan  : $angkatan
            
            Terdaftar sebagai mahasiswa TI UIN Salatiga.
        """.trimIndent()

        // Tampilkan output dan buat TextView menjadi terlihat
        tvOutput.text = outputText
        tvOutput.visibility = View.VISIBLE
    }
}