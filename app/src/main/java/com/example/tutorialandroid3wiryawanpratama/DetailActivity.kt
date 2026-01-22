package com.example.tutorialandroid3wiryawanpratama

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider

class DetailActivity : AppCompatActivity() {

    private lateinit var viewModel: MahasiswaViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvNim = findViewById<TextView>(R.id.tvNim)
        val tvProdi = findViewById<TextView>(R.id.tvProdi)

        val nama = intent.getStringExtra("NAMA")
        val nim = intent.getStringExtra("NIM")
        val prodi = intent.getStringExtra("PRODI")

        tvNama.text = "Nama : $nama"
        tvNim.text = "NIM : $nim"
        tvProdi.text = "Prodi : $prodi"
    }

}
