# UangSakuKu

Aplikasi Android sederhana untuk mencatat belanja harian dan melihat sisa uang saku. Cukup isi nama barang dan harganya, nanti total pengeluaran dan sisa uang saku langsung dihitung otomatis.

Proyek UAS Pemrograman Berbasis Mobile (FT-454), Kelompok 05, Prodi Teknologi Informasi, Universitas Teuku Umar.

**Video presentasi:** https://youtu.be/VAtjxk5nw8M

## Kenapa kami membuat aplikasi ini

Uang saku sering habis lebih cepat dari perkiraan karena pengeluaran kecil seperti jajan, fotokopi, atau ongkos jarang dicatat. Mencatat di buku atau notes HP juga repot karena harus menghitung manual. UangSakuKu dibuat supaya mahasiswa dan pelajar bisa tahu ke mana uangnya pergi tanpa perlu akun dan tanpa internet.

## Fitur

- Tambah, ubah, dan hapus catatan belanja (nama barang, harga, dan catatan)
- Ringkasan di Beranda: sisa uang saku, total keluar, dan bar persentase terpakai
- Peringatan warna merah kalau pengeluaran sudah melebihi uang saku
- Cari barang berdasarkan nama
- Atur jumlah uang saku di layar Pengaturan
- Bagikan catatan belanja ke aplikasi lain
- Mode tampilan terang, gelap, atau mengikuti sistem
- Hapus semua catatan sekaligus, dengan konfirmasi
- Pesan saat data kosong, pencarian tidak ditemukan, atau gagal dimuat
- Data tetap tersimpan walaupun aplikasi ditutup

## Teknologi

- Kotlin dan Jetpack Compose (Material 3)
- Navigation Compose, dengan 4 layar: Beranda, Form, Detail, Pengaturan
- ViewModel dan UiState
- Room untuk menyimpan catatan belanja
- Preferences DataStore untuk menyimpan uang saku dan pilihan tema
- JUnit untuk unit test fungsi logika

| | Versi |
|---|---|
| Android Gradle Plugin | 8.13.0 |
| Kotlin | 2.3.0 |
| KSP | 2.3.4 |
| Compose BOM | 2025.09.00 |
| Room | 2.8.5 |
| Navigation Compose | 2.9.5 |
| DataStore | 1.1.7 |
| minSdk / targetSdk | 26 / 36 |

Semua versi pustaka ada di `gradle/libs.versions.toml`.

## Cara menjalankan

1. Clone repositori ini atau ekstrak file zip-nya.
2. Buka Android Studio, pilih **File > Open**, lalu pilih folder proyek (yang berisi `settings.gradle.kts`).
3. Tunggu Gradle Sync selesai. Pertama kali perlu internet untuk mengunduh pustaka.
4. Pilih emulator atau HP Android (minimal Android 8.0), lalu tekan **Run**.

Aplikasi ini tidak memakai API, jadi tidak perlu kunci API atau pengaturan tambahan.

Kalau Sync gagal karena versi Kotlin dan KSP tidak cocok, sesuaikan nilai `ksp` di `gradle/libs.versions.toml`.

## Struktur proyek

```
com.kelompok5.uangsakuku
├── MainActivity.kt
├── UangSakuKuApp.kt
├── data/         Belanja, BelanjaDao, AppDatabase, BelanjaRepository, PengaturanRepository
├── util/         Format.kt, Logika.kt
└── ui/
    ├── AppViewModelProvider.kt
    ├── navigation/   AppNavigation.kt
    ├── theme/        Color, Type, Theme
    ├── components/   BelanjaItem, RingkasanCard, PesanKeadaan
    ├── home/         HomeScreen, HomeViewModel
    ├── detail/       DetailScreen, DetailViewModel
    ├── form/         FormScreen, FormViewModel
    └── settings/     SettingsScreen, SettingsViewModel
```

Alurnya: layar (Compose) → ViewModel → Repository → Room / DataStore.

## Pengujian

- 16 skenario uji manual dijalankan di HP Samsung Galaxy A54, semuanya lulus.
- 11 unit test di `app/src/test/.../LogikaTest.kt`, semuanya lulus. Untuk menjalankannya, klik kanan file `LogikaTest.kt` lalu pilih **Run**.

Rincian tiap skenario ada di laporan.

## Tim

| Nama | NIM | Bagian |
|---|---|---|
| Teuku Fajar Rizki (ketua) | 2305903040068 | Navigasi, integrasi, konfigurasi Gradle, GitHub, APK |
| Agil Adinda Riza | 2305903040075 | Lapisan data (Room, DataStore, repository) |
| Tara Rosita | 2305903040033 | Layar Beranda |
| Syarifah Alya Ramatillah | 2305903040006 | Layar Form dan Detail |
| Rani Dhairi Ummayyah Maha | 2305903040040 | Tema, layar Pengaturan, unit test |

Dosen pengampu: Rivansyah Suhendra, S.Kom., M.T.

## Sumber

- Pola `AppViewModelProvider` mengikuti codelab resmi [Android Basics with Compose](https://developer.android.com/courses/android-basics-compose/course). Sumbernya juga ditulis sebagai komentar di kodenya.
- Ikon dari Material Icons (Apache License 2.0).
- Dokumentasi resmi Android untuk Compose, Navigation, Room, dan DataStore.
