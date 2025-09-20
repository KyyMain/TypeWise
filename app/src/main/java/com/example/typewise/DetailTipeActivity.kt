package com.example.typewise

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class DetailTipeActivity : AppCompatActivity() {

    private lateinit var tvTypeTitle: TextView
    private lateinit var tvTypeNickname: TextView
    private lateinit var tvTypeDescription: TextView
    private lateinit var tvStrengths: TextView
    private lateinit var tvWeaknesses: TextView
    private lateinit var tvCareer: TextView
    private lateinit var btnKembali: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_type_detail)

        // Initialize UI components
        tvTypeTitle = findViewById(R.id.tvTypeTitle)
        tvTypeNickname = findViewById(R.id.tvTypeNickname)
        tvTypeDescription = findViewById(R.id.tvTypeDescription)
        tvStrengths = findViewById(R.id.tvStrengths)
        tvWeaknesses = findViewById(R.id.tvWeaknesses)
        tvCareer = findViewById(R.id.tvCareer)
        btnKembali = findViewById(R.id.btnKembali)

        // Get MBTI type from intent
        val mbtiType = intent.getStringExtra("TYPE") ?: "UNKNOWN"

        // Set the type information
        displayTypeInfo(mbtiType)

        // Set up back button
        btnKembali.setOnClickListener {
            finish()
        }
    }

    private fun displayTypeInfo(type: String) {
        // Set type title
        tvTypeTitle.text = type

        when (type) {
            "INTJ" -> {
                tvTypeNickname.text = "Si Arsitek"
                tvTypeDescription.text = "INTJ adalah tipe yang strategis dan independen. Anda memiliki cara berpikir yang orisinal dan dorongan untuk menerapkan ide-ide Anda. Anda skeptis, mandiri, dan memiliki standar tinggi untuk diri sendiri dan orang lain.\n\nINTJ adalah perencana strategis yang mampu melihat implikasi jangka panjang dan mengorganisir dunia di sekitar mereka berdasarkan pengetahuan dan visi mereka. Mereka ingin memahami prinsip-prinsip dasar yang mendasari segala sesuatu dan menciptakan sistem yang logis dan terstruktur."
                tvStrengths.text = "• Pemikir strategis dengan kemampuan analitis yang kuat\n• Mandiri dan memiliki pendirian yang kuat\n• Memiliki visi jangka panjang\n• Dapat melihat pola dan koneksi yang tidak disadari orang lain\n• Memiliki standar tinggi dan selalu berusaha meningkatkan diri"
                tvWeaknesses.text = "• Dapat terlalu kritis dan keras kepala\n• Kadang kurang sensitif terhadap perasaan orang lain\n• Cenderung perfeksionis\n• Dapat kesulitan mengekspresikan emosi\n• Terlalu yakin dengan pandangan mereka sendiri"
                tvCareer.text = "• Ilmuwan atau Peneliti\n• Insinyur atau Arsitek\n• Analis Sistem\n• Perencana Strategis\n• Dokter Spesialis\n• Pengacara\n• Konsultan Manajemen\n• Pengembang Perangkat Lunak"
            }
            "INTP" -> {
                tvTypeNickname.text = "Si Pemikir"
                tvTypeDescription.text = "INTP adalah tipe yang analitis dan konseptual. Anda memiliki keingintahuan intelektual yang tinggi dan senang memecahkan masalah yang kompleks. Anda mandiri, skeptis, dan menghargai logika di atas segalanya.\n\nINTP mencari dan menganalisis teori dan kemungkinan untuk menemukan kebenaran dan pemahaman yang lebih dalam. Mereka adalah pemikir abstrak yang memiliki kemampuan luar biasa untuk mengenali pola dan menemukan solusi inovatif untuk masalah yang kompleks."
                tvStrengths.text = "• Pemikir abstrak dengan kemampuan analitis yang sangat baik\n• Original dan mampu melihat pola yang tidak dilihat orang lain\n• Selalu ingin tahu dan haus pengetahuan\n• Dapat menemukan solusi inovatif untuk masalah kompleks\n• Logis dan objektif dalam menganalisis situasi"
                tvWeaknesses.text = "• Dapat terlalu tenggelam dalam teori dan mengabaikan detail praktis\n• Kadang sulit menyelesaikan proyek karena selalu mencari solusi yang lebih baik\n• Mungkin mengabaikan aspek emosional dalam interaksi sosial\n• Dapat kesulitan dengan rutinitas dan struktur\n• Cenderung terlalu kritis terhadap diri sendiri"
                tvCareer.text = "• Ilmuwan atau Peneliti\n• Ahli Matematika\n• Profesor atau Akademisi\n• Pengembang Perangkat Lunak\n• Analis Sistem\n• Ekonom\n• Penulis Teknis\n• Arsitek"
            }
            "ENTJ" -> {
                tvTypeNickname.text = "Si Komandan"
                tvTypeDescription.text = "ENTJ adalah tipe yang tegas dan strategis. Anda adalah pemimpin alami yang menyukai tantangan intelektual. Anda tegas, logis, dan memiliki visi jangka panjang untuk perbaikan.\n\nENTJ adalah pemimpin yang percaya diri dan berorientasi pada hasil. Mereka ahli dalam melihat ketidakefisienan dan mengembangkan rencana jangka panjang untuk mengatasi masalah kompleks. Mereka senang mengambil tanggung jawab dan memimpin tim menuju tujuan bersama."
                tvStrengths.text = "• Pemimpin alami dengan kemampuan organisasi yang kuat\n• Berpikir strategis dan efisien\n• Tegas dan percaya diri\n• Memiliki kemampuan analitis yang kuat\n• Selalu mendorong perbaikan dan kemajuan"
                tvWeaknesses.text = "• Bisa terlalu dominan dan otoriter\n• Tidak sabar dengan ketidakefisienan\n• Kadang kurang sensitif terhadap perasaan orang lain\n• Terlalu kritis dan menuntut\n• Dapat mengesampingkan kebutuhan diri sendiri untuk mencapai tujuan"
                tvCareer.text = "• Eksekutif Perusahaan\n• Konsultan Manajemen\n• Pengacara\n• Pengusaha\n• Manajer Proyek\n• Direktur Keuangan\n• Pemimpin Militer\n• Politisi"
            }
            "ENTP" -> {
                tvTypeNickname.text = "Si Debater"
                tvTypeDescription.text = "ENTP adalah tipe yang inventif dan mencari stimulasi intelektual. Anda cepat tanggap, inovatif, dan suka tantangan baru. Anda serbaguna, suka berargumen, dan selalu mencari kemungkinan baru.\n\nENTP adalah pemikir cepat yang menikmati debat dan diskusi intelektual. Mereka dapat melihat koneksi antara konsep yang tampaknya tidak terkait dan selalu mencari cara untuk mendorong batas-batas yang ada. Mereka memprioritaskan kemungkinan dan inovasi di atas keamanan dan stabilitas."
                tvStrengths.text = "• Sangat inovatif dan kreatif\n• Pandai dalam debat dan komunikasi\n• Cepat memahami konsep kompleks\n• Adaptif dan fleksibel\n• Selalu tertarik dengan ide-ide baru dan perspektif yang berbeda"
                tvWeaknesses.text = "• Bisa argumentatif dan memprovokasi hanya untuk kesenangan\n• Cepat bosan dengan rutinitas\n• Kadang melompat dari satu ide ke ide lain tanpa menyelesaikannya\n• Mungkin mengabaikan detail dan prosedur yang diperlukan\n• Dapat kesulitan dalam manajemen waktu"
                tvCareer.text = "• Pengusaha\n• Pengacara\n• Konsultan\n• Ilmuwan atau Peneliti\n• Analis Pemasaran\n• Pengembang Perangkat Lunak\n• Jurnalis\n• Strategis Kreatif"
            }
            "INFJ" -> {
                tvTypeNickname.text = "Si Penasihat"
                tvTypeDescription.text = "INFJ adalah tipe yang insightful dan visioner. Anda memiliki intuisi yang kuat tentang orang lain dan berkomitmen pada pertumbuhan pribadi. Anda idealis, terorganisir, dan memiliki nilai-nilai yang kuat.\n\nINFJ dapat melihat apa yang tersembunyi di bawah permukaan dan memahami motivasi serta kebutuhan orang lain dengan intuitif. Mereka memiliki kecenderungan untuk membantu orang lain dalam tumbuh dan berkembang, serta memiliki visi jelas tentang bagaimana segala sesuatu dapat diperbaiki."
                tvStrengths.text = "• Memiliki wawasan mendalam tentang orang dan situasi\n• Visioner dan kreatif dalam pemecahan masalah\n• Memiliki integritas tinggi dan komitmen kuat pada nilai-nilai\n• Peduli dan empatis terhadap orang lain\n• Mampu menginspirasi orang lain untuk berkembang"
                tvWeaknesses.text = "• Cenderung perfeksionis\n• Bisa terlalu idealis dan kurang realistis\n• Sulit membuka diri dan menunjukkan kerentanan\n• Sensitif terhadap kritik dan konflik\n• Cenderung memendam stress hingga mencapai titik kritis"
                tvCareer.text = "• Konselor atau Terapis\n• Penulis\n• Guru atau Profesor\n• Pekerja Sosial\n• Pemimpin Organisasi Non-Profit\n• Psikolog\n• Dokter\n• Konsultan Pengembangan Organisasi"
            }
            "INFP" -> {
                tvTypeNickname.text = "Si Mediator"
                tvTypeDescription.text = "INFP adalah tipe yang idealis dan setia pada nilai-nilai Anda. Anda adaptif, perhatian, dan ingin membantu orang lain memenuhi potensi mereka. Anda kreatif, reflektif, dan mencari keharmonisan.\n\nINFP memiliki idealisme yang kuat dan dorongan untuk menciptakan dunia yang lebih baik. Mereka memiliki kemampuan mendalam untuk memahami orang lain, sangat kreatif, dan memiliki imajinasi yang kaya. Mereka memprioritaskan autentisitas dan pertumbuhan pribadi."
                tvStrengths.text = "• Memiliki imajinasi yang kuat dan kreativitas tinggi\n• Empati yang mendalam terhadap orang lain\n• Nilai-nilai personal yang kuat dan integritas\n• Dedikasi terhadap hal-hal yang mereka percayai\n• Kemampuan untuk melihat potensi dalam diri orang lain"
                tvWeaknesses.text = "• Terlalu idealis dan kadang tidak realistis\n• Sensitif terhadap kritik dan konflik\n• Bisa terlalu perfeksionis dalam mengejar nilai-nilai\n• Sulit dalam situasi yang menuntut kepraktisan\n• Cenderung menghindari konfrontasi"
                tvCareer.text = "• Penulis atau Seniman\n• Psikolog atau Konselor\n• Guru\n• Pekerja Sosial\n• Desainer\n• Editor\n• Pekerja Kemanusiaan\n• Penulis Kreatif"
            }
            "ENFJ" -> {
                tvTypeNickname.text = "Si Protagonis"
                tvTypeDescription.text = "ENFJ adalah tipe yang hangat dan peduli. Anda responsif terhadap kebutuhan orang lain, merupakan komunikator alami, dan pemimpin yang inspiratif. Anda diplomatik dan memiliki kemampuan sosial yang kuat.\n\nENFJ memiliki bakat alami untuk menginspirasi dan memotivasi orang lain. Mereka dapat melihat potensi dalam setiap orang dan bekerja tanpa lelah untuk membantu orang lain mencapai tujuan mereka. Mereka sangat empatik dan fokus pada menciptakan harmoni dalam hubungan."
                tvStrengths.text = "• Pemimpin karismatik dan inspiratif\n• Sangat empatis dan pemahaman terhadap kebutuhan orang lain\n• Komunikator yang sangat baik dan persuasif\n• Selalu ingin membantu orang lain berkembang\n• Autentik dan berfokus pada potensi manusia"
                tvWeaknesses.text = "• Bisa terlalu idealis dan mengabaikan realitas\n• Kadang mengabaikan kebutuhan sendiri untuk membantu orang lain\n• Terlalu sensitif terhadap kritik atau konflik\n• Cenderung terlalu melibatkan diri dalam masalah orang lain\n• Sulit mengambil keputusan objektif dalam situasi emosional"
                tvCareer.text = "• Pendidik atau Trainer\n• HR Manager\n• Konselor atau Terapis\n• Manajer Public Relations\n• Pemimpin Organisasi Non-Profit\n• Pekerja Sosial\n• Sales Executive\n• Pemimpin Agama"
            }
            "ENFP" -> {
                tvTypeNickname.text = "Si Kampiun"
                tvTypeDescription.text = "ENFP adalah tipe yang kreatif dan antusias. Anda melihat kemungkinan-kemungkinan di segala hal dan menyukai memulai proyek baru. Anda hangat, imajinatif, dan penuh semangat.\n\nENFP memiliki semangat yang tak terbatas untuk eksplorasi ide-ide baru dan kemungkinan. Mereka sangat adaptif, energik, dan memiliki kemampuan untuk menginspirasi orang lain. Mereka menghargai kebebasan pribadi dan mendorong pertumbuhan dan perkembangan."
                tvStrengths.text = "• Sangat kreatif dan imajinatif\n• Penuh energi dan antusiasme\n• Memiliki kemampuan komunikasi yang kuat\n• Bisa melihat potensi dalam ide dan orang\n• Fleksibel dan adaptif terhadap situasi baru"
                tvWeaknesses.text = "• Bisa terlalu optimis dan kurang realistis\n• Sulit fokus pada satu hal untuk waktu yang lama\n• Kadang kesulitan menyelesaikan proyek yang sudah dimulai\n• Tidak suka dengan rutinitas dan struktur ketat\n• Dapat kesulitan dalam manajemen waktu"
                tvCareer.text = "• Konsultan\n• Penulis Kreatif\n• Pengusaha\n• Terapis atau Konselor\n• Pemasaran dan PR\n• Pekerja Sosial\n• Pendidik\n• Pengembang Produk"
            }
            "ISTJ" -> {
                tvTypeNickname.text = "Si Inspektur"
                tvTypeDescription.text = "ISTJ adalah tipe yang praktis dan berorientasi pada fakta. Anda dapat diandalkan, terorganisir, dan memiliki pendekatan logis untuk pemecahan masalah. Anda menghargai tradisi, keamanan, dan keteraturan.\n\nISTJ adalah orang yang tenang, serius, dan dapat diandalkan. Mereka memiliki pendekatan metodis dan teliti terhadap semua tugas. Mereka menghargai stabilitas, keamanan, dan menjunjung tinggi tradisi dan pengalaman yang terbukti berhasil."
                tvStrengths.text = "• Teliti, bertanggung jawab, dan dapat diandalkan\n• Realistis dan pragmatis\n• Terorganisir dan sistematis\n• Menjunjung tinggi komitmen dan janji\n• Berorientasi pada fakta dan detail"
                tvWeaknesses.text = "• Mungkin terlalu kaku dan resisten terhadap perubahan\n• Kurang spontan dan fleksibel\n• Kadang sulit menerima ide-ide baru yang belum terbukti\n• Dapat mengabaikan dimensi emosional dari situasi\n• Terlalu fokus pada aturan dan prosedur"
                tvCareer.text = "• Akuntan atau Auditor\n• Manajer Operasional\n• Polisi atau Penegak Hukum\n• Insinyur\n• Dokter\n• Pengacara\n• Manajer Proyek\n• Analis Keuangan"
            }
            "ISFJ" -> {
                tvTypeNickname.text = "Si Pelindung"
                tvTypeDescription.text = "ISFJ adalah tipe yang perhatian dan detail-oriented. Anda setia, pengasih, dan teliti. Anda menghargai harmoni dan keamanan, serta memiliki memori yang sangat baik untuk detail yang relevan dengan nilai-nilai Anda.\n\nISFJ adalah orang yang tenang, baik hati, dan sangat peduli pada kesejahteraan orang-orang di sekitar mereka. Mereka memiliki ingatan yang kuat untuk detail, terutama yang berkaitan dengan orang yang mereka sayangi. Mereka bekerja keras untuk menciptakan lingkungan yang terorganisir dan harmonis."
                tvStrengths.text = "• Pengasuh alami dengan perhatian terhadap kebutuhan orang lain\n• Kemampuan observasi yang kuat dan memori detail yang baik\n• Setia dan berkomitmen pada tanggung jawab\n• Praktis dan berorientasi pada bantuan nyata\n• Sabar dan teliti dalam semua tugas"
                tvWeaknesses.text = "• Bisa terlalu mengabaikan kebutuhan sendiri demi orang lain\n• Sulit menolak permintaan atau menetapkan batasan\n• Kadang terlalu sensitif terhadap kritik\n• Terlalu menekankan stabilitas sehingga takut perubahan\n• Dapat kesulitan melihat gambaran besar"
                tvCareer.text = "• Perawat atau Tenaga Medis\n• Guru\n• Administrator Kantor\n• Akuntan\n• Pekerja Sosial\n• HR Specialist\n• Konselor\n• Pustakawan"
            }
            "ESTJ" -> {
                tvTypeNickname.text = "Si Eksekutif"
                tvTypeDescription.text = "ESTJ adalah tipe yang efisien dan berorientasi pada hasil. Anda praktis, realistis, dan bertanggung jawab. Anda menyukai struktur, rutinitas, dan aturan yang jelas.\n\nESTJ adalah orang yang terorganisir dan berorientasi pada tugas. Mereka menyukai keteraturan dan struktur, serta memiliki etika kerja yang kuat. Mereka percaya pada aturan dan prosedur yang jelas, dan mereka dapat diandalkan untuk menyelesaikan tugas secara efektif dan efisien."
                tvStrengths.text = "• Terorganisir dan efisien dalam mengelola tugas\n• Dapat diandalkan dan berkomitmen pada tugas\n• Memiliki etika kerja yang kuat\n• Jelas dan tegas dalam komunikasi\n• Praktis dan berorientasi pada hasil"
                tvWeaknesses.text = "• Bisa terlalu kaku dengan aturan dan tradisi\n• Kadang kurang sensitif terhadap kebutuhan emosional orang lain\n• Sulit menerima ide-ide alternatif atau perubahan\n• Cenderung melihat hal-hal secara hitam-putih\n• Kesulitan menangani ketidakpastian"
                tvCareer.text = "• Manajer atau Administrator\n• Militer atau Penegak Hukum\n• Akuntan atau Auditor\n• Direktur Keuangan\n• Supervisor Produksi\n• Hakim\n• Eksekutif Bisnis\n• Kontraktor"
            }
            "ESFJ" -> {
                tvTypeNickname.text = "Si Konsul"
                tvTypeDescription.text = "ESFJ adalah tipe yang ramah dan kooperatif. Anda menghargai harmoni, merupakan pemain tim yang baik, dan peka terhadap kebutuhan orang lain. Anda terorganisir, sadar akan detail, dan tradisional.\n\nESFJ adalah orang yang hangat, bersahabat, dan selalu berusaha membantu orang lain. Mereka sangat terorganisir dan bekerja keras untuk memenuhi tanggung jawab mereka. Mereka menghargai tradisi, keluarga, dan memiliki rasa kewajiban yang kuat untuk melayani komunitas mereka."
                tvStrengths.text = "• Kooperatif dan senang bekerja dalam tim\n• Peduli pada kesejahteraan orang lain\n• Mampu membuat orang merasa diterima dan dihargai\n• Sangat setia pada institusi dan hubungan\n• Praktis dan berorientasi pada tradisi dan nilai"
                tvWeaknesses.text = "• Bisa terlalu khawatir tentang status sosial dan penerimaan\n• Sangat membutuhkan apresiasi dan validasi\n• Mungkin menghindari konflik yang diperlukan\n• Terlalu mengabaikan kebutuhan sendiri\n• Sulit beradaptasi dengan perubahan besar"
                tvCareer.text = "• Perawat atau Tenaga Kesehatan\n• Guru\n• Customer Service Manager\n• HR Specialist\n• Event Planner\n• Administrator\n• Pekerja Sosial\n• Sales Representative"
            }
            "ISTP" -> {
                tvTypeNickname.text = "Si Pengrajin"
                tvTypeDescription.text = "ISTP adalah tipe yang logis dan adaptif. Anda pengamat yang tajam dengan pemahaman yang baik tentang bagaimana sesuatu bekerja. Anda tenang dalam krisis, pragmatis, dan memiliki kemampuan analisis yang kuat.\n\nISTP adalah orang yang menikmati tantangan dan memiliki kemampuan praktis yang luar biasa. Mereka terampil menganalisis situasi dan menemukan solusi cepat untuk masalah teknis. Mereka nilai kebebasan dan kemandirian, serta cenderung hidup di saat ini daripada merencanakan masa depan."
                tvStrengths.text = "• Sangat mampu menangani situasi darurat dengan tenang\n• Pribadi yang praktis dengan keahlian teknis\n• Fleksibel dan berorientasi pada solusi\n• Kemampuan observasi yang tajam\n• Independen dan mandiri"
                tvWeaknesses.text = "• Bisa terlalu fokus pada proyek menarik dan mengabaikan deadline\n• Kadang sulit berkomitmen jangka panjang\n• Mungkin kurang ekspresif secara emosional\n• Cenderung mengambil risiko tanpa mempertimbangkan konsekuensi\n• Dapat mengabaikan struktur dan aturan"
                tvCareer.text = "• Teknisi atau Mekanik\n• Insinyur\n• Pilot\n• Ahli Komputer\n• Penegak Hukum\n• Kontraktor\n• Ahli Forensik\n• Atlet"
            }
            "ISFP" -> {
                tvTypeNickname.text = "Si Seniman"
                tvTypeDescription.text = "ISFP adalah tipe yang sensitif dan artistik. Anda ramah, menyenangkan, dan menikmati momen saat ini. Anda menyukai kebebasan pribadi, memiliki nilai-nilai kuat, dan mencari pengalaman hidup yang bermakna.\n\nISFP adalah orang yang lembut, sensitif, dan memiliki selera estetika yang kuat. Mereka hidup di saat ini dan menikmati pengalaman sensori. Mereka cenderung menjaga nilai-nilai dan keyakinan mereka secara pribadi, tetapi sangat setia pada apa yang mereka yakini."
                tvStrengths.text = "• Penuh perhatian dan peka terhadap kebutuhan orang lain\n• Kreatif dan memiliki selera estetika yang baik\n• Fleksibel dan menikmati momen saat ini\n• Menghargai keharmonisan dan keseimbangan\n• Sangat setia pada nilai-nilai personal"
                tvWeaknesses.text = "• Cenderung menghindari konflik meskipun diperlukan\n• Sulit menerima kritik konstruktif\n• Kadang terlalu fokus pada pengalaman langsung\n• Dapat kesulitan dengan perencanaan jangka panjang\n• Mungkin kurang assertif dalam menyampaikan kebutuhan"
                tvCareer.text = "• Seniman atau Desainer\n• Perawat atau Tenaga Kesehatan\n• Chef\n• Terapis Fisik\n• Fotografer\n• Pekerja Sosial\n• Stylist\n• Musisi"
            }
            "ESTP" -> {
                tvTypeNickname.text = "Si Pengusaha"
                tvTypeDescription.text = "ESTP adalah tipe yang energik dan spontan. Anda pragmatis, perhatian pada detail, dan menyukai aksi. Anda fleksibel, adaptif, dan memiliki kemampuan pemecahan masalah yang praktis.\n\nESTP adalah orang yang spontan dan berorientasi pada aksi. Mereka sangat adaptif dan menikmati tantangan. Mereka memiliki kemampuan observasi yang tajam dan dapat dengan cepat menilai situasi untuk menemukan solusi praktis. Mereka hidup di saat ini dan menikmati pengalaman sensori."
                tvStrengths.text = "• Berorientasi pada tindakan dan hasil langsung\n• Mampu beradaptasi dengan cepat pada situasi baru\n• Pengamat yang baik dan cepat menilai situasi\n• Memiliki keterampilan negosiasi yang kuat\n• Menikmati tantangan dan pengalaman baru"
                tvWeaknesses.text = "• Bisa terlalu impulsif dalam pengambilan keputusan\n• Tidak sabar dengan teori atau konsep abstrak\n• Kadang mengambil risiko yang tidak perlu\n• Mungkin menunda tugas yang membosankan\n• Dapat kesulitan dengan perencanaan jangka panjang"
                tvCareer.text = "• Wirausaha\n• Sales Executive\n• Agen Real Estate\n• Manajer Marketing\n• Penegak Hukum\n• Atlet\n• Teknisi Darurat\n• Trader Saham"
            }
            "ESFP" -> {
                tvTypeNickname.text = "Si Penghibur"
                tvTypeDescription.text = "ESFP adalah tipe yang antusias dan menyenangkan. Anda menikmati orang lain dan pengalaman baru. Anda spontan, optimis, dan menyukai berada di pusat perhatian.\n\nESFP adalah orang yang ramah, hangat, dan penuh semangat. Mereka menikmati hidup dan mencari kesenangan dalam setiap kesempatan. Mereka sangat memperhatikan orang-orang di sekitar mereka dan memiliki kesenangan alami dalam membuat orang lain bahagia. Mereka fleksibel, adaptif, dan sangat hadir di saat ini."
                tvStrengths.text = "• Ramah, antusias, dan optimis\n• Spontan dan membawa energi positif\n• Praktis dan berorientasi pada solusi langsung\n• Penuh perhatian terhadap kebutuhan fisik dan emosional orang lain\n• Adaptif dan fleksibel dalam situasi sosial"
                tvWeaknesses.text = "• Mungkin menghindari konflik dan situasi tidak menyenangkan\n• Kurang fokus pada rencana jangka panjang\n• Kadang sulit berkonsentrasi pada satu tugas\n• Sensitif terhadap kritik\n• Terlalu fokus pada pengalaman langsung dan kesenangan"
                tvCareer.text = "• Hospitality Management\n• Event Planner\n• Pengajar\n• Sales Representative\n• Public Relations\n• Perawat atau Terapis\n• Customer Service\n• Entertainer atau Presenter"
            }
            else -> {
                tvTypeNickname.text = "Tipe Tidak Dikenal"
                tvTypeDescription.text = "Informasi untuk tipe ini tidak tersedia."
                tvStrengths.text = "Tidak tersedia"
                tvWeaknesses.text = "Tidak tersedia"
                tvCareer.text = "Tidak tersedia"
            }
        }
    }
}