package com.example.tutorialandroid3wiryawanpratama

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: MahasiswaViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewModel = ViewModelProvider(this)[MahasiswaViewModel::class.java]

        val etNama = findViewById<EditText>(R.id.etNama)
        val etNim = findViewById<EditText>(R.id.etNim)
        val etProdi = findViewById<EditText>(R.id.etProdi)
        val btnKirim = findViewById<Button>(R.id.btnKirim)

        btnKirim.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("NAMA", etNama.text.toString())
            intent.putExtra("NIM", etNim.text.toString())
            intent.putExtra("PRODI", etProdi.text.toString())
            startActivity(intent)
        }

    }
}
