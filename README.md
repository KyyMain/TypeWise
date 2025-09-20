# TypeWise

<p align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/icon.png" alt="TypeWise Logo" width="128">
</p>

<p align="center">
  <strong>TypeWise</strong> membantu Anda memahami preferensi kepribadian MBTI melalui tes interaktif dan panduan tipe yang kaya informasi.
</p>

<p align="center">
  <a href="https://img.shields.io/badge/Android-API_28+-3DDC84?logo=android&logoColor=white"><img src="https://img.shields.io/badge/Android-API_28+-3DDC84?logo=android&logoColor=white" alt="Android API"></a>
  <a href="https://img.shields.io/badge/Kotlin-1.9.0-7F52FF?logo=kotlin&logoColor=white"><img src="https://img.shields.io/badge/Kotlin-1.9.0-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin"></a>
  <a href="https://img.shields.io/badge/Gradle-8.6-blue?logo=gradle"><img src="https://img.shields.io/badge/Gradle-8.6-blue?logo=gradle" alt="Gradle"></a>
</p>

## Sekilas
- Aplikasi Android native berbahasa Indonesia untuk mengukur dan mempelajari tipe kepribadian MBTI.
- Menyajikan alur pengguna yang ringkas: splash, beranda, tes, hasil, dan ensiklopedia tipe.
- Seluruh konten tersimpan lokal sehingga dapat digunakan tanpa koneksi internet.
- Dibangun sebagai proyek Android Studio dengan struktur standar Gradle.

## Fitur Utama
- Tes MBTI 30 pertanyaan dengan empat opsi jawaban yang menjaga konteks dimensi E/I, S/N, T/F, dan J/P.
- Sistem navigasi progresif (berikut/sebelumnya) lengkap dengan indikator status pilihan yang ramah pengguna.
- Perhitungan hasil otomatis dengan persentase kecenderungan tiap dimensi serta ringkasan deskriptif tipe MBTI.
- Riwayat hasil terakhir tersimpan di `SharedPreferences` dan dapat diakses ulang dari beranda.
- Ensiklopedia tipe interaktif yang mengelompokkan 16 tipe ke dalam Analyst, Diplomat, Sentinel, dan Explorer beserta detail kekuatan, tantangan, dan rekomendasi karier.

## Teknologi dan Arsitektur
- Ditulis sepenuhnya dengan Kotlin (AndroidX AppCompat + ConstraintLayout + CardView).
- Menggunakan Gradle versi 8.6 dan Android Gradle Plugin 8.6.0.
- Memanfaatkan `lifecycleScope` dan `kotlinx.coroutines` untuk transisi splash yang halus.
- State ringan dan data hasil disimpan lokal melalui `SharedPreferences`.
- Mendukung Material 3 untuk styling modern di beberapa komponen Compose apabila dibutuhkan.

## Struktur Proyek
```
TypeWise/
  app/
    src/
      main/
        java/com/example/typewise/   # Activity utama dan layar detail MBTI
        res/layout/                  # Layout XML untuk splash, beranda, tes, hasil, dan katalog tipe
        res/drawable/                # Aset latar, bentuk tombol, dan indikator pilihan
        res/mipmap-*/                # Ikon aplikasi TypeWise
      androidTest/                   # Contoh kerangka instrumented test
      test/                          # Unit test dasar
  gradle/                            # Konfigurasi versi dependensi terpusat
```

## Alur Pengguna
1. Splash dua detik menyapa pengguna dengan identitas visual TypeWise.
2. Beranda menawarkan akses cepat ke Tes Kepribadian, Lihat Hasil Terakhir, dan Jelajahi Tipe.
3. Pengguna menjawab 30 pertanyaan; progress dapat mundur-maju sebelum mengirim hasil.
4. Halaman hasil menampilkan kode MBTI, penjelasan deskriptif, dan persentase tiap dimensi.
5. Ensiklopedia tipe memungkinkan eksplorasi tiap kelompok dan detail tipe secara mendalam.

## Menjalankan Proyek
- **Prasyarat**: Android Studio Hedgehog atau lebih baru, JDK 17, perangkat/emulator Android 9 (API 28) ke atas.
- **Sinkronisasi**: Buka folder `TypeWise` melalui `Open Existing Project`, lalu biarkan Gradle sinkron otomatis.
- **Menjalankan di IDE**: Pilih modul `app`, tentukan perangkat target, kemudian klik `Run`.
- **Menjalankan via CLI**: Gunakan `./gradlew assembleDebug` (atau `.\gradlew.bat assembleDebug` di Windows) untuk menghasilkan APK debug pada `app/build/outputs/apk/debug/`.
- **Pengujian**: Jalankan `./gradlew test` untuk unit test JVM dan `./gradlew connectedAndroidTest` bila emulator atau perangkat terhubung.

## Tangkapan Layar
<p align="center">
  <h3>Tampilan Beranda TypeWise</h3>
  <img src="docs/images/home.png" alt="Tampilan Beranda TypeWise" width="320">
  <h3>Tampilan Tes Kepribadian TypeWise</h3>
  <img src="docs/images/tes.png" alt="Tampilan Tes TypeWise" width="320">
  <h3>Tampilan Hasil Tes Kepribadian TypeWise</h3>
  <img src="docs/images/hasil.png" alt="Tampilan Hasil Tes TypeWise" width="320">
  <h3>Tampilan Katalog Tipe Kepribadian TypeWise</h3>
  <img src="docs/images/tipe.png" alt="Tampilan Tipe Kepribadian TypeWise" width="320">
</p>

## Pengembangan Lanjutan
- Penambahan penyimpanan multi-riwayat hasil beserta grafik tren.
- Integrasi Compose penuh untuk layar tes dan hasil agar konsisten dengan Material 3.
- Lokalisasi tambahan atau konten edukasi lanjutan seputar MBTI.
- Ekspor dan berbagi hasil dalam format gambar atau PDF.

## Lisensi
- Proyek ini dirilis di bawah [Lisensi MIT](LICENSE). Silakan lihat berkas lisensi untuk detail penggunaan dan distribusi.
