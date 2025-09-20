package com.example.typewise

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val startTestButton: Button = findViewById(R.id.btnMulaiTes)
        val viewResultsButton: Button = findViewById(R.id.btnLihatHasil)
        val studyTypesButton: Button = findViewById(R.id.btnTipePribadi)

        startTestButton.setOnClickListener {
            // Pindah ke activity untuk tes kepribadian
            startActivity(Intent(this, TesActivity::class.java))
        }

        viewResultsButton.setOnClickListener {
            // Pindah ke activity untuk hasil tes
            startActivity(Intent(this, HasilActivity::class.java))
        }

        studyTypesButton.setOnClickListener {
            // Pindah ke activity untuk belajar tipe kepribadian
            startActivity(Intent(this, TipeActivity::class.java))
        }
    }
}
