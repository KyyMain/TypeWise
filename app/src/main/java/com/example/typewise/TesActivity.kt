package com.example.typewise

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class TesActivity : AppCompatActivity() {

    // Deklarasi variabel untuk UI elements
    private lateinit var tvPertanyaan: TextView
    private lateinit var btnPrevious: Button
    private lateinit var btnNext: Button

    // Variabel untuk opsi jawaban (layout container)
    private lateinit var option1Layout: View
    private lateinit var option2Layout: View
    private lateinit var option3Layout: View
    private lateinit var option4Layout: View

    // Variabel untuk teks opsi
    private lateinit var option1Text: TextView
    private lateinit var option2Text: TextView
    private lateinit var option3Text: TextView
    private lateinit var option4Text: TextView

    // Variabel untuk indikator (bulatan)
    private lateinit var indicator1: View
    private lateinit var indicator2: View
    private lateinit var indicator3: View
    private lateinit var indicator4: View

    // List pertanyaan tes MBTI
    private val pertanyaanList = listOf(
        // E vs I: Ekstrovert vs Introvert (pertanyaan 1-8)
        "1. Bagaimana Anda mendapatkan energi?",
        "2. Dalam situasi sosial baru, Anda cenderung:",
        "3. Bagaimana Anda merespon saat menghadapi masalah?",
        "4. Saat Anda memiliki waktu luang, Anda lebih suka:",
        "5. Setelah aktivitas sosial yang panjang, Anda biasanya merasa:",
        "6. Anda lebih produktif bekerja:",
        "7. Saat berada di pesta atau acara sosial, Anda biasanya:",
        "8. Anda cenderung membangun pertemanan dengan cara:",

        // S vs N: Sensing vs Intuition (pertanyaan 9-16)
        "9. Saat mengamati informasi, Anda lebih fokus pada:",
        "10. Saat belajar hal baru, Anda lebih tertarik pada:",
        "11. Saat memproses informasi, Anda lebih memilih:",
        "12. Anda lebih menghargai:",
        "13. Dalam membaca buku atau menonton film, Anda lebih tertarik pada:",
        "14. Anda lebih percaya pada:",
        "15. Saat mempertimbangkan situasi, Anda cenderung berfokus pada:",
        "16. Anda lebih memilih petunjuk yang:",

        // T vs F: Thinking vs Feeling (pertanyaan 17-23)
        "17. Dalam mengambil keputusan, Anda cenderung:",
        "18. Kritik yang Anda berikan biasanya:",
        "19. Dalam situasi konflik, Anda lebih mementingkan:",
        "20. Anda lebih menghargai diri sendiri ketika:",
        "21. Saat teman menceritakan masalahnya, Anda biasanya:",
        "22. Saat menganalisis argumen, Anda lebih memperhatikan:",
        "23. Kompetensi yang paling Anda kembangkan adalah:",

        // J vs P: Judging vs Perceiving (pertanyaan 24-30)
        "24. Dalam menyelesaikan tugas, Anda lebih suka:",
        "25. Bagaimana Anda merencanakan kegiatan sehari-hari?",
        "26. Terhadap peraturan dan struktur, Anda merasa:",
        "27. Anda merasa lebih nyaman ketika:",
        "28. Dalam manajemen waktu, Anda cenderung:",
        "29. Saat menghadapi tenggat waktu, Anda biasanya:",
        "30. Meja kerja atau ruang pribadi Anda biasanya:"
    )

    // List pilihan jawaban
    private val pilihanJawabanList = listOf(
        // E vs I: Ekstrovert vs Introvert (jawaban 1-8)
        listOf(
            "Berinteraksi dengan orang lain dan lingkungan eksternal (E)",
            "Merenung dan menghabiskan waktu sendiri (I)",
            "Kombinasi keduanya, tapi lebih suka keramaian (E)",
            "Kombinasi keduanya, tapi lebih suka kesendirian (I)"
        ),
        listOf(
            "Mudah berkenalan dan berbicara dengan banyak orang (E)",
            "Lebih nyaman mengamati dulu sebelum berinteraksi (I)",
            "Mencari teman yang sudah dikenal untuk berinteraksi (E)",
            "Lebih suka percakapan mendalam dengan sedikit orang (I)"
        ),
        listOf(
            "Mendiskusikannya dengan orang lain untuk mencari solusi (E)",
            "Memikirkannya sendiri secara mendalam (I)",
            "Mencoba beberapa solusi dengan bantuan orang lain (E)",
            "Menganalisis masalah sendiri sebelum mencari bantuan (I)"
        ),
        listOf(
            "Bertemu dan berbicara dengan teman atau keluarga (E)",
            "Menikmati hobi atau aktivitas sendiri (I)",
            "Mengunjungi tempat ramai dan bersosialisasi (E)",
            "Bersantai di rumah dengan buku atau film (I)"
        ),
        listOf(
            "Bersemangat dan ingin melakukan lebih banyak aktivitas sosial (E)",
            "Lelah dan butuh waktu sendiri untuk mengisi ulang energi (I)",
            "Puas tapi masih memiliki energi untuk aktivitas lain (E)",
            "Senang bisa segera kembali ke ruang pribadi (I)"
        ),
        listOf(
            "Dalam kelompok atau tim dengan banyak interaksi (E)",
            "Sendiri dengan konsentrasi penuh tanpa gangguan (I)",
            "Dengan beberapa teman dekat yang bisa diajak berdiskusi (E)",
            "Di tempat tenang dengan sedikit interupsi (I)"
        ),
        listOf(
            "Berinteraksi dengan banyak orang dan membuat koneksi baru (E)",
            "Mengamati dan berinteraksi dengan beberapa orang tertentu (I)",
            "Menjadi pusat perhatian dan membuat suasana hidup (E)",
            "Mencari tempat yang tenang atau percakapan yang lebih mendalam (I)"
        ),
        listOf(
            "Bertemu orang baru dan memperluas lingkaran sosial (E)",
            "Menjalin hubungan yang lebih dalam dengan sedikit orang (I)",
            "Mengorganisir kegiatan kelompok dan acara sosial (E)",
            "Menghabiskan waktu berkualitas dengan teman-teman dekat (I)"
        ),

        // S vs N: Sensing vs Intuition (jawaban 9-16)
        listOf(
            "Detail konkret dan fakta yang dapat diamati (S)",
            "Pola, hubungan, dan kemungkinan-kemungkinan (N)",
            "Pengalaman praktis dan solusi yang terbukti (S)",
            "Gambaran besar dan potensi inovatif (N)"
        ),
        listOf(
            "Aplikasi praktis dan langkah-langkah yang jelas (S)",
            "Konsep, teori, dan implikasi yang lebih luas (N)",
            "Contoh nyata dan kasus yang spesifik (S)",
            "Menghubungkan ide-ide dan mengeksplorasi kemungkinan (N)"
        ),
        listOf(
            "Informasi yang pasti, terukur, dan faktual (S)",
            "Melihat kemungkinan dan makna di balik informasi (N)",
            "Pendekatan langkah demi langkah yang teliti (S)",
            "Mengikuti intuisi dan menghubungkan berbagai ide (N)"
        ),
        listOf(
            "Pengalaman nyata dan pengetahuan praktis (S)",
            "Inovasi, kreativitas, dan perspektif baru (N)",
            "Metode yang telah terbukti dan dapat diandalkan (S)",
            "Mengeksplorasi ide-ide abstrak dan kemungkinan (N)"
        ),
        listOf(
            "Detail, latar tempat, dan deskripsi fisik (S)",
            "Makna tersembunyi, simbolisme, dan tema (N)",
            "Alur cerita yang jelas dan kronologis (S)",
            "Hubungan antar karakter dan perkembangan ide (N)"
        ),
        listOf(
            "Pengalaman dan fakta yang dapat diverifikasi (S)",
            "Intuisi dan kemungkinan teoritis (N)",
            "Apa yang terbukti berhasil di masa lalu (S)",
            "Potensi dan kemungkinan di masa depan (N)"
        ),
        listOf(
            "Situasi saat ini dan detail yang relevan (S)",
            "Implikasi jangka panjang dan kemungkinan (N)",
            "Fakta-fakta konkret dan realitas praktis (S)",
            "Makna di balik kejadian dan pola yang terbentuk (N)"
        ),
        listOf(
            "Spesifik, konkret, dan mendetail (S)",
            "Umum dengan ruang untuk interpretasi (N)",
            "Langkah demi langkah dengan contoh nyata (S)",
            "Menjelaskan prinsip dasar dan membiarkan detailnya fleksibel (N)"
        ),

        // T vs F: Thinking vs Feeling (jawaban 17-23)
        listOf(
            "Menganalisis secara objektif berdasarkan logika (T)",
            "Mempertimbangkan nilai dan dampak pada orang lain (F)",
            "Mencari konsistensi dan prinsip yang rasional (T)",
            "Berusaha memenuhi kebutuhan emosional yang terlibat (F)"
        ),
        listOf(
            "Langsung, jujur, dan fokus pada perbaikan (T)",
            "Halus, mendukung, dan memperhatikan perasaan (F)",
            "Menunjukkan inkonsistensi logis dan kesalahan (T)",
            "Memberikan dukungan terlebih dahulu, lalu saran (F)"
        ),
        listOf(
            "Kebenaran dan keadilan berdasarkan prinsip yang jelas (T)",
            "Harmoni dan kesejahteraan semua pihak yang terlibat (F)",
            "Mencari solusi logis terlepas dari perasaan (T)",
            "Menjaga hubungan baik dan perasaan orang lain (F)"
        ),
        listOf(
            "Membuat keputusan efektif berdasarkan analisis (T)",
            "Membantu dan mendukung orang lain dengan tulus (F)",
            "Mencapai target dan mengatasi masalah (T)",
            "Dihargai dan menjaga hubungan baik dengan orang lain (F)"
        ),
        listOf(
            "Memberikan solusi praktis dan logis (T)",
            "Mendengarkan dan memberikan dukungan emosional (F)",
            "Menganalisis masalah dan mencari akar penyebabnya (T)",
            "Berempati dan memahami perasaan mereka (F)"
        ),
        listOf(
            "Logika dan konsistensi dari argumen (T)",
            "Nilai dan dampak pada orang-orang yang terlibat (F)",
            "Kekuatan bukti dan fakta pendukung (T)",
            "Niat dan motivasi orang yang berargumen (F)"
        ),
        listOf(
            "Kemampuan analitis dan pemecahan masalah (T)",
            "Memahami orang lain dan membangun hubungan (F)",
            "Obyektivitas dan berpikir kritis (T)",
            "Empati dan mendukung perkembangan orang lain (F)"
        ),

        // J vs P: Judging vs Perceiving (jawaban 24-30)
        listOf(
            "Mengikuti rencana dan jadwal yang teratur (J)",
            "Beradaptasi dan fleksibel sesuai kebutuhan (P)",
            "Menyelesaikan tugas jauh sebelum tenggat waktu (J)",
            "Bekerja di bawah tekanan dan mendekati tenggat waktu (P)"
        ),
        listOf(
            "Membuat daftar dan jadwal yang terstruktur (J)",
            "Menyesuaikan dengan apa yang terjadi secara spontan (P)",
            "Menetapkan prioritas dan mengikutinya dengan konsisten (J)",
            "Tetap terbuka terhadap perubahan rencana dan kesempatan (P)"
        ),
        listOf(
            "Nyaman dengan adanya struktur dan panduan yang jelas (J)",
            "Lebih suka fleksibilitas dan kebebasan berimprovisasi (P)",
            "Peraturan membuat hidup lebih efisien dan teratur (J)",
            "Peraturan terlalu membatasi kreativitas dan adaptasi (P)"
        ),
        listOf(
            "Semuanya direncanakan dan diputuskan dengan jelas (J)",
            "Tetap terbuka pada pilihan dan kemungkinan baru (P)",
            "Hidup teratur dengan rutinitas yang dapat diandalkan (J)",
            "Hidup spontan yang dipenuhi dengan kejutan dan variasi (P)"
        ),
        listOf(
            "Menyelesaikan satu tugas sebelum memulai yang lain (J)",
            "Beralih antar tugas sesuai minat dan energi (P)",
            "Mengikuti jadwal dan daftar tugas yang sudah dibuat (J)",
            "Improvisasi dan menyesuaikan prioritas sesuai situasi (P)"
        ),
        listOf(
            "Segera memulai dan bekerja secara konsisten (J)",
            "Mengumpulkan lebih banyak informasi dan opsi (P)",
            "Menetapkan jadwal dan tugas dengan jelas (J)",
            "Bekerja dalam lonjakan energi saat mendekati deadline (P)"
        ),
        listOf(
            "Terorganisir dengan sistem yang jelas (J)",
            "Sedikit berantakan dengan sistem acak yang hanya Anda pahami (P)",
            "Rapi dengan semua barang pada tempatnya (J)",
            "Berubah-ubah, kadang rapi dan kadang berantakan (P)"
        )
    )

    // Array untuk menyimpan jawaban user
    private val jawabanUser = IntArray(30) { -1 }

    // Array untuk menyimpan skor dimensi MBTI
    private val mbtiScores = IntArray(4) { 0 } // [E/I, S/N, T/F, J/P]

    // Indeks pertanyaan saat ini
    private var currentQuestionIndex = 0

    // Pilihan yang dipilih untuk pertanyaan saat ini
    private var selectedOption = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tes)

        // Inisialisasi UI elements
        tvPertanyaan = findViewById(R.id.tvPertanyaan)
        btnPrevious = findViewById(R.id.btnPrevious)
        btnNext = findViewById(R.id.btnNext)

        // Inisialisasi layout opsi
        option1Layout = findViewById(R.id.option1Layout)
        option2Layout = findViewById(R.id.option2Layout)
        option3Layout = findViewById(R.id.option3Layout)
        option4Layout = findViewById(R.id.option4Layout)

        // Inisialisasi teks opsi
        option1Text = findViewById(R.id.option1Text)
        option2Text = findViewById(R.id.option2Text)
        option3Text = findViewById(R.id.option3Text)
        option4Text = findViewById(R.id.option4Text)

        // Inisialisasi indikator (bulatan)
        indicator1 = findViewById(R.id.indicator1)
        indicator2 = findViewById(R.id.indicator2)
        indicator3 = findViewById(R.id.indicator3)
        indicator4 = findViewById(R.id.indicator4)

        // Setup click listeners untuk opsi
        setupOptionClickListeners()

        // Tampilkan pertanyaan pertama
        showQuestion(currentQuestionIndex)

        // Event listener untuk tombol Previous
        btnPrevious.setOnClickListener {
            if (currentQuestionIndex > 0) {
                currentQuestionIndex--
                showQuestion(currentQuestionIndex)
            }
        }

        // Event listener untuk tombol Next
        btnNext.setOnClickListener {
            // Periksa apakah user sudah memilih jawaban
            if (jawabanUser[currentQuestionIndex] == -1) {
                Toast.makeText(this, "Silakan pilih salah satu jawaban", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (currentQuestionIndex < pertanyaanList.size - 1) {
                // Masih ada pertanyaan berikutnya
                currentQuestionIndex++
                showQuestion(currentQuestionIndex)
            } else {
                // Ini adalah pertanyaan terakhir, hitung hasil dan tampilkan
                calculateMBTIResults()
            }
        }
    }

    // Setup click listeners untuk opsi jawaban
    private fun setupOptionClickListeners() {
        val optionLayouts = listOf(option1Layout, option2Layout, option3Layout, option4Layout)
        val indicators = listOf(indicator1, indicator2, indicator3, indicator4)

        // Tambahkan click listener untuk setiap opsi
        optionLayouts.forEachIndexed { index, layout ->
            layout.setOnClickListener {
                // Reset semua indikator dan background
                resetAllOptions()

                // Set opsi ini sebagai terpilih
                indicators[index].setBackgroundResource(R.drawable.selected_circle)
                layout.setBackgroundResource(R.drawable.selected_option_background)

                // Simpan jawaban
                selectedOption = index
                jawabanUser[currentQuestionIndex] = index
            }
        }
    }

    // Reset semua opsi ke tampilan tidak terpilih
    private fun resetAllOptions() {
        val optionLayouts = listOf(option1Layout, option2Layout, option3Layout, option4Layout)
        val indicators = listOf(indicator1, indicator2, indicator3, indicator4)

        // Reset background untuk semua layout dan indikator
        optionLayouts.forEach {
            it.setBackgroundResource(R.drawable.option_background)
        }

        indicators.forEach {
            it.setBackgroundResource(R.drawable.unselected_circle)
        }
    }

    // Fungsi untuk menampilkan pertanyaan dan pilihan jawaban
    private fun showQuestion(index: Int) {
        tvPertanyaan.text = pertanyaanList[index]

        // Set teks untuk setiap opsi
        option1Text.text = pilihanJawabanList[index][0]
        option2Text.text = pilihanJawabanList[index][1]
        option3Text.text = pilihanJawabanList[index][2]
        option4Text.text = pilihanJawabanList[index][3]

        // Reset semua opsi ke tampilan tidak terpilih
        resetAllOptions()

        // Jika sudah ada jawaban sebelumnya, tampilkan sebagai terpilih
        if (jawabanUser[index] != -1) {
            val selectedIndex = jawabanUser[index]
            val optionLayouts = listOf(option1Layout, option2Layout, option3Layout, option4Layout)
            val indicators = listOf(indicator1, indicator2, indicator3, indicator4)

            // Set opsi yang dipilih sebelumnya
            optionLayouts[selectedIndex].setBackgroundResource(R.drawable.selected_option_background)
            indicators[selectedIndex].setBackgroundResource(R.drawable.selected_circle)

            // Update variabel selectedOption
            selectedOption = selectedIndex
        } else {
            // Reset selectedOption jika tidak ada jawaban sebelumnya
            selectedOption = -1
        }

        // Sembunyikan tombol Previous pada pertanyaan pertama
        btnPrevious.isEnabled = index > 0
    }

    // Fungsi untuk menghitung dan menampilkan hasil MBTI
    private fun calculateMBTIResults() {
        // Reset skor MBTI
        for (i in mbtiScores.indices) {
            mbtiScores[i] = 0
        }

        // Hitung skor untuk setiap dimensi MBTI berdasarkan jawaban
        for (i in jawabanUser.indices) {
            val answer = jawabanUser[i]
            if (answer != -1) {
                when (i) {
                    // E/I questions (0-7)
                    in 0..7 -> {
                        if (answer == 0 || answer == 2) mbtiScores[0]++ // E
                        else if (answer == 1 || answer == 3) mbtiScores[0]-- // I
                    }
                    // S/N questions (8-15)
                    in 8..15 -> {
                        if (answer == 0 || answer == 2) mbtiScores[1]++ // S
                        else if (answer == 1 || answer == 3) mbtiScores[1]-- // N
                    }
                    // T/F questions (16-22)
                    in 16..22 -> {
                        if (answer == 0 || answer == 2) mbtiScores[2]++ // T
                        else if (answer == 1 || answer == 3) mbtiScores[2]-- // F
                    }
                    // J/P questions (23-29)
                    in 23..29 -> {
                        if (answer == 0 || answer == 2) mbtiScores[3]++ // J
                        else if (answer == 1 || answer == 3) mbtiScores[3]-- // P
                    }
                }
            }
        }

        // Tentukan tipe MBTI berdasarkan skor
        val mbtiType = StringBuilder()
        mbtiType.append(if (mbtiScores[0] >= 0) "E" else "I")
        mbtiType.append(if (mbtiScores[1] >= 0) "S" else "N")
        mbtiType.append(if (mbtiScores[2] >= 0) "T" else "F")
        mbtiType.append(if (mbtiScores[3] >= 0) "J" else "P")

        // Hitung persentase untuk setiap dimensi menggunakan helper function yang baru
        val eiPercentage = calculatePercentage(0)
        val snPercentage = calculatePercentage(1)
        val tfPercentage = calculatePercentage(2)
        val jpPercentage = calculatePercentage(3)

        // Simpan hasil di SharedPreferences
        val sharedPreferences = getSharedPreferences("TypeWisePrefs", MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        editor.putString("mbtiType", mbtiType.toString())
        editor.putInt("eiPercentage", eiPercentage)
        editor.putInt("snPercentage", snPercentage)
        editor.putInt("tfPercentage", tfPercentage)
        editor.putInt("jpPercentage", jpPercentage)
        editor.apply()

        // Pindah ke hasil
        val intent = Intent(this, HasilActivity::class.java)
        startActivity(intent)
        finish()
    }

    // Helper function untuk menghitung persentase kecenderungan
    private fun calculatePercentage(score: Int, maxScore: Int): Int {
        // Convert score to absolute value and to percentage (50% is neutral)
        val absScore = Math.abs(score)
        return 50 + (absScore * 50 / maxScore) * (if (score >= 0) 1 else -1)
    }

    // Helper function untuk menentukan hasil persentase yang lebih akurat
    private fun calculatePercentage(dimension: Int): Int {
        val totalQuestions = when(dimension) {
            0 -> 8  // E/I
            1 -> 8  // S/N
            2 -> 7  // T/F
            3 -> 7  // J/P
            else -> 8
        }

        val score = mbtiScores[dimension]
        val absScore = Math.abs(score)
        return 50 + (absScore * 50 / totalQuestions) * (if (score >= 0) 1 else -1)
    }
}