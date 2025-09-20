package com.example.typewise

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class TipeActivity : AppCompatActivity() {

    // UI Elements
    private lateinit var btnKembali: Button
    private lateinit var tvTipeTitle: TextView
    private lateinit var tvTipeDesc: TextView

    // Navigation Buttons for MBTI Types
    private lateinit var btnAnalyst: CardView
    private lateinit var btnDiplomat: CardView
    private lateinit var btnSentinel: CardView
    private lateinit var btnExplorer: CardView

    // Type Cards
    private lateinit var cardINTJ: CardView
    private lateinit var cardINTP: CardView
    private lateinit var cardENTJ: CardView
    private lateinit var cardENTP: CardView

    private lateinit var cardINFJ: CardView
    private lateinit var cardINFP: CardView
    private lateinit var cardENFJ: CardView
    private lateinit var cardENFP: CardView

    private lateinit var cardISTJ: CardView
    private lateinit var cardISFJ: CardView
    private lateinit var cardESTJ: CardView
    private lateinit var cardESFJ: CardView

    private lateinit var cardISTP: CardView
    private lateinit var cardISFP: CardView
    private lateinit var cardESTP: CardView
    private lateinit var cardESFP: CardView

    // Current visible group
    private var currentGroup: String = "overview"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tipe)

        // Initialize UI Components
        btnKembali = findViewById(R.id.btnKembali)
        tvTipeTitle = findViewById(R.id.tvTipeTitle)
        tvTipeDesc = findViewById(R.id.tvTipeDesc)

        // Initialize Group Buttons
        btnAnalyst = findViewById(R.id.btnAnalyst)
        btnDiplomat = findViewById(R.id.btnDiplomat)
        btnSentinel = findViewById(R.id.btnSentinel)
        btnExplorer = findViewById(R.id.btnExplorer)

        // Initialize Type Cards
        cardINTJ = findViewById(R.id.cardINTJ)
        cardINTP = findViewById(R.id.cardINTP)
        cardENTJ = findViewById(R.id.cardENTJ)
        cardENTP = findViewById(R.id.cardENTP)

        cardINFJ = findViewById(R.id.cardINFJ)
        cardINFP = findViewById(R.id.cardINFP)
        cardENFJ = findViewById(R.id.cardENFJ)
        cardENFP = findViewById(R.id.cardENFP)

        cardISTJ = findViewById(R.id.cardISTJ)
        cardISFJ = findViewById(R.id.cardISFJ)
        cardESTJ = findViewById(R.id.cardESTJ)
        cardESFJ = findViewById(R.id.cardESFJ)

        cardISTP = findViewById(R.id.cardISTP)
        cardISFP = findViewById(R.id.cardISFP)
        cardESTP = findViewById(R.id.cardESTP)
        cardESFP = findViewById(R.id.cardESFP)

        // Set click listeners for navigation
        btnKembali.setOnClickListener {
            if (currentGroup == "overview") {
                // Return to main activity
                finish()
            } else {
                // Return to overview
                showOverview()
            }
        }

        // Set click listeners for category buttons
        btnAnalyst.setOnClickListener { showGroup("analyst") }
        btnDiplomat.setOnClickListener { showGroup("diplomat") }
        btnSentinel.setOnClickListener { showGroup("sentinel") }
        btnExplorer.setOnClickListener { showGroup("explorer") }

        // Set click listeners for individual type cards
        setupTypeCardListeners()

        // Show the overview by default
        showOverview()
    }

    private fun setupTypeCardListeners() {
        // Analysts
        cardINTJ.setOnClickListener { showTypeDetail("INTJ") }
        cardINTP.setOnClickListener { showTypeDetail("INTP") }
        cardENTJ.setOnClickListener { showTypeDetail("ENTJ") }
        cardENTP.setOnClickListener { showTypeDetail("ENTP") }

        // Diplomats
        cardINFJ.setOnClickListener { showTypeDetail("INFJ") }
        cardINFP.setOnClickListener { showTypeDetail("INFP") }
        cardENFJ.setOnClickListener { showTypeDetail("ENFJ") }
        cardENFP.setOnClickListener { showTypeDetail("ENFP") }

        // Sentinels
        cardISTJ.setOnClickListener { showTypeDetail("ISTJ") }
        cardISFJ.setOnClickListener { showTypeDetail("ISFJ") }
        cardESTJ.setOnClickListener { showTypeDetail("ESTJ") }
        cardESFJ.setOnClickListener { showTypeDetail("ESFJ") }

        // Explorers
        cardISTP.setOnClickListener { showTypeDetail("ISTP") }
        cardISFP.setOnClickListener { showTypeDetail("ISFP") }
        cardESTP.setOnClickListener { showTypeDetail("ESTP") }
        cardESFP.setOnClickListener { showTypeDetail("ESFP") }
    }

    private fun showOverview() {
        currentGroup = "overview"

        // Update title and description
        tvTipeTitle.text = "Tipe Kepribadian MBTI"
        tvTipeDesc.text = "MBTI (Myers-Briggs Type Indicator) mengklasifikasikan kepribadian ke dalam 16 tipe berdasarkan 4 dimensi: Ekstrovert/Introvert, Sensing/Intuition, Thinking/Feeling, dan Judging/Perceiving. Pilih kelompok tipe untuk melihat lebih detail."

        // Show category buttons
        findViewById<View>(R.id.groupCategories).visibility = View.VISIBLE

        // Hide all type groups
        findViewById<View>(R.id.groupAnalyst).visibility = View.GONE
        findViewById<View>(R.id.groupDiplomat).visibility = View.GONE
        findViewById<View>(R.id.groupSentinel).visibility = View.GONE
        findViewById<View>(R.id.groupExplorer).visibility = View.GONE

    }

    private fun showGroup(group: String) {
        currentGroup = group

        // Hide category buttons
        findViewById<View>(R.id.groupCategories).visibility = View.GONE

        // Hide all type groups first
        findViewById<View>(R.id.groupAnalyst).visibility = View.GONE
        findViewById<View>(R.id.groupDiplomat).visibility = View.GONE
        findViewById<View>(R.id.groupSentinel).visibility = View.GONE
        findViewById<View>(R.id.groupExplorer).visibility = View.GONE

        // Show the selected group
        when (group) {
            "analyst" -> {
                findViewById<View>(R.id.groupAnalyst).visibility = View.VISIBLE
                tvTipeTitle.text = "Tipe Analyst"
                tvTipeDesc.text = "Tipe Analyst (NT) adalah pemikir strategis yang mengutamakan logika dan rasionalitas. Mereka berfokus pada sistem, pola, dan memiliki kecenderungan untuk inovasi dan perbaikan."
            }
            "diplomat" -> {
                findViewById<View>(R.id.groupDiplomat).visibility = View.VISIBLE
                tvTipeTitle.text = "Tipe Diplomat"
                tvTipeDesc.text = "Tipe Diplomat (NF) adalah idealis yang mengutamakan nilai, harmoni, dan pengembangan diri. Mereka memiliki kemampuan empati yang kuat dan sering menjadi pemimpin yang inspiratif."
            }
            "sentinel" -> {
                findViewById<View>(R.id.groupSentinel).visibility = View.VISIBLE
                tvTipeTitle.text = "Tipe Sentinel"
                tvTipeDesc.text = "Tipe Sentinel (SJ) adalah praktis, dapat diandalkan, dan menghargai tradisi. Mereka menjunjung tinggi keamanan, stabilitas, dan memiliki rasa tanggung jawab yang kuat."
            }
            "explorer" -> {
                findViewById<View>(R.id.groupExplorer).visibility = View.VISIBLE
                tvTipeTitle.text = "Tipe Explorer"
                tvTipeDesc.text = "Tipe Explorer (SP) adalah spontan, fleksibel, dan hidup di masa kini. Mereka mampu beradaptasi dengan cepat, pengambil risiko, dan ahli dalam memecahkan masalah praktis."
            }
        }


    }

    private fun showTypeDetail(type: String) {
        // Create intent to show detail
        val intent = Intent(this, DetailTipeActivity::class.java)
        intent.putExtra("TYPE", type)
        startActivity(intent)
    }
}