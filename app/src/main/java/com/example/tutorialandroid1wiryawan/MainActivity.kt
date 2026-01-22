package com.example.tutorialandroid1wiryawan

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spinner = findViewById<Spinner>(R.id.spProdi)
        val prodilist = arrayOf(
            "Teknik Informatika",
            "Teknik Mesin",
            "Teknik Mekatronika"
        )

        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            prodilist
        )

        val btnKirim = findViewById<Button>(R.id.btnkirim)
        btnKirim.setOnClickListener {
            kirimBundle(it)
        }
    }


    fun kirimBundle(view: View) {
        val nama = findViewById<EditText>(R.id.etNama).text.toString()
        val prodi = findViewById<Spinner>(R.id.spProdi).selectedItem.toString()

        val rgJenjang = findViewById<RadioGroup>(R.id.rgJenjang)
        val jenjang = when (rgJenjang.checkedRadioButtonId) {
            R.id.rbD3 -> "D3"
            R.id.rbD4 -> "D4"
            else -> "Tidak dipilih"
        }

        val beasiswa = findViewById<CheckBox>(R.id.cbBeasiswa).isChecked

        // Bundle
        val bundle = Bundle().apply {
            putString("NAMA", nama)
            putString("PRODI", prodi)
            putString("JENJANG", jenjang)
            putBoolean("BEASISWA", beasiswa)
        }

        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtras(bundle)
        startActivity(intent)
    }
}
