package com.example.typewise

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HasilActivity : AppCompatActivity() {

    private lateinit var tvTipeKepribadian: TextView
    private lateinit var tvDeskripsi: TextView
    private lateinit var tvTipeE: TextView
    private lateinit var tvTipeS: TextView
    private lateinit var tvTipeT: TextView
    private lateinit var tvTipeJ: TextView
    private lateinit var btnKembali: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hasil)

        // Inisialisasi UI elements
        tvTipeKepribadian = findViewById(R.id.tvTipeKepribadian)
        tvDeskripsi = findViewById(R.id.tvDeskripsi)
        tvTipeE = findViewById(R.id.tvTipeA) // Reuse existing TextViews
        tvTipeS = findViewById(R.id.tvTipeB)
        tvTipeT = findViewById(R.id.tvTipeC)
        tvTipeJ = findViewById(R.id.tvTipeD)
        btnKembali = findViewById(R.id.btnKembali)

        // Ambil hasil dari SharedPreferences
        val sharedPreferences = getSharedPreferences("TypeWisePrefs", MODE_PRIVATE)
        val mbtiType = sharedPreferences.getString("mbtiType", "XXXX")
        val eiPercentage = sharedPreferences.getInt("eiPercentage", 50)
        val snPercentage = sharedPreferences.getInt("snPercentage", 50)
        val tfPercentage = sharedPreferences.getInt("tfPercentage", 50)
        val jpPercentage = sharedPreferences.getInt("jpPercentage", 50)

        // Tampilkan tipe MBTI
        tvTipeKepribadian.text = mbtiType

        // Tampilkan deskripsi berdasarkan tipe MBTI
        tvDeskripsi.text = getDescriptionForType(mbtiType ?: "XXXX")

        // Tampilkan persentase untuk setiap dimensi
        tvTipeE.text = "Ekstrovert (E) vs Introvert (I): ${getScoreText(eiPercentage, "E", "I")}"
        tvTipeS.text = "Sensing (S) vs Intuition (N): ${getScoreText(snPercentage, "S", "N")}"
        tvTipeT.text = "Thinking (T) vs Feeling (F): ${getScoreText(tfPercentage, "T", "F")}"
        tvTipeJ.text = "Judging (J) vs Perceiving (P): ${getScoreText(jpPercentage, "J", "P")}"

        // Set listener untuk tombol kembali
        btnKembali.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    // Helper function untuk menampilkan skor dan kecenderungan
    private fun getScoreText(percentage: Int, leftType: String, rightType: String): String {
        return when {
            percentage > 90 -> "$leftType sangat dominan (${percentage}%)"
            percentage > 80 -> "$leftType sangat kuat (${percentage}%)"
            percentage > 65 -> "$leftType kuat (${percentage}%)"
            percentage > 55 -> "$leftType sedang (${percentage}%)"
            percentage > 45 -> "Cenderung seimbang, sedikit ke $leftType (${percentage}%)"
            percentage == 50 -> "Seimbang sempurna (50%)"
            percentage < 10 -> "$rightType sangat dominan (${100 - percentage}%)"
            percentage < 20 -> "$rightType sangat kuat (${100 - percentage}%)"
            percentage < 35 -> "$rightType kuat (${100 - percentage}%)"
            percentage < 45 -> "$rightType sedang (${100 - percentage}%)"
            else -> "Cenderung seimbang, sedikit ke $rightType (${100 - percentage}%)"
        }
    }

    // Fungsi untuk mendapatkan deskripsi tipe MBTI
    private fun getDescriptionForType(type: String): String {
        return when(type) {
            "ISTJ" -> "Praktis dan berorientasi pada fakta. Anda dapat diandalkan, terorganisir, dan memiliki pendekatan logis untuk pemecahan masalah. Anda menghargai tradisi, keamanan, dan keteraturan."

            "ISFJ" -> "Perhatian dan detail-oriented. Anda setia, pengasih, dan teliti. Anda menghargai harmoni dan keamanan, serta memiliki memori yang sangat baik untuk detail yang relevan dengan nilai-nilai Anda."

            "INFJ" -> "Insightful dan visioner. Anda memiliki intuisi yang kuat tentang orang lain dan berkomitmen pada pertumbuhan pribadi. Anda idealis, terorganisir, dan memiliki nilai-nilai yang kuat."

            "INTJ" -> "Strategis dan independen. Anda memiliki cara berpikir yang orisinal dan dorongan untuk menerapkan ide-ide Anda. Anda skeptis, mandiri, dan memiliki standar tinggi untuk diri sendiri dan orang lain."

            "ISTP" -> "Logis dan adaptif. Anda pengamat yang tajam dengan pemahaman yang baik tentang bagaimana sesuatu bekerja. Anda tenang dalam krisis, pragmatis, dan memiliki kemampuan analisis yang kuat."

            "ISFP" -> "Sensitif dan artistik. Anda ramah, menyenangkan, dan menikmati momen saat ini. Anda menyukai kebebasan pribadi, memiliki nilai-nilai kuat, dan mencari pengalaman hidup yang bermakna."

            "INFP" -> "Idealis dan setia pada nilai-nilai Anda. Anda adaptif, perhatian, dan ingin membantu orang lain memenuhi potensi mereka. Anda kreatif, reflektif, dan mencari keharmonisan."

            "INTP" -> "Analitis dan konseptual. Anda memiliki keingintahuan intelektual yang tinggi dan senang memecahkan masalah yang kompleks. Anda mandiri, skeptis, dan menghargai logika di atas segalanya."

            "ESTP" -> "Energik dan spontan. Anda pragmatis, perhatian pada detail, dan menyukai aksi. Anda fleksibel, adaptif, dan memiliki kemampuan pemecahan masalah yang praktis."

            "ESFP" -> "Antusias dan menyenangkan. Anda menikmati orang lain dan pengalaman baru. Anda spontan, optimis, dan menyukai berada di pusat perhatian."

            "ENFP" -> "Kreatif dan antusias. Anda melihat kemungkinan-kemungkinan di segala hal dan menyukai memulai proyek baru. Anda hangat, imajinatif, dan penuh semangat."

            "ENTP" -> "Inventif dan stimulasi intelektual. Anda cepat tanggap, inovatif, dan suka tantangan baru. Anda serbaguna, suka berargumen, dan selalu mencari kemungkinan baru."

            "ESTJ" -> "Efisien dan berorientasi pada hasil. Anda praktis, realistis, dan bertanggung jawab. Anda menyukai struktur, rutinitas, dan aturan yang jelas."

            "ESFJ" -> "Ramah dan kooperatif. Anda menghargai harmoni, merupakan pemain tim yang baik, dan peka terhadap kebutuhan orang lain. Anda terorganisir, sadar akan detail, dan tradisional."

            "ENFJ" -> "Hangat dan peduli. Anda responsive terhadap kebutuhan orang lain, merupakan komunikator alami, dan pemimpin yang inspiratif. Anda diplomatik dan memiliki kemampuan sosial yang kuat."

            "ENTJ" -> "Tegas dan strategis. Anda adalah pemimpin alami yang menyukai tantangan intelektual. Anda tegas, logis, dan memiliki visi jangka panjang untuk perbaikan."

            else -> "Tipe MBTI Anda tidak dapat ditentukan dengan jelas. Pertimbangkan untuk mengambil tes lagi dengan lebih reflektif terhadap preferensi alami Anda."
        }
    }
}