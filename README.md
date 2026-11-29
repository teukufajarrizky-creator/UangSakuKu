# UangSakuKu – Kelompok 5 (UAS Pemrograman Berbasis Mobile)

Aplikasi pencatat nama barang dan harga belanja, menampilkan **total uang keluar** dan **sisa uang saku**.
Sumber data: **Room** (catatan belanja) + **Preferences DataStore** (uang saku & mode tema).

Tim: Teuku Fajar Rizki (ketua), Agil Adinda Riza, Tara Rosita, Syarifah Alya Ramatillah, Rani Dhairi Ummayyah Maha.

---

## 1. Cara membuka proyek (±5 menit)

Proyek ini **sudah lengkap dan bisa di-import langsung** (sudah ada file Gradle, manifest, tema, dan ikon).

1. Ekstrak `UangSakuKu_Kelompok5.zip` ke folder biasa (jangan dibuka dari dalam zip; hindari path yang sangat panjang).
2. Android Studio → **File > Open** → pilih folder `UangSakuKu_Kelompok5` (folder yang berisi `settings.gradle.kts`).
3. Tunggu **Gradle Sync** selesai (pertama kali butuh internet untuk mengunduh Gradle 8.13 dan pustaka).
4. Pilih emulator atau HP (USB debugging) lalu tekan **Run**.

Pengaturan yang sudah terpasang: `applicationId = com.kelompok5.uangsakuku`, `minSdk = 26`, `versionName = 1.0.0`, ikon koin sendiri (adaptive icon), tema warna sendiri.

**Versi alat yang dipakai:** AGP 8.13.0, Gradle 8.13, Kotlin 2.3.0, KSP 2.3.4, Compose BOM 2025.09.00, Room 2.8.5, Navigation 2.9.5, DataStore 1.1.7. Semuanya diatur di `gradle/libs.versions.toml`.

**Jika Sync gagal:**
- Pesan soal versi AGP/plugin: klik tautan *Upgrade* yang disarankan Android Studio, atau samakan `agp` dan `gradle-wrapper.properties` dengan versi yang ia sarankan.
- Error soal KSP/Kotlin tidak cocok: ubah `ksp` di `libs.versions.toml` (daftar versi: github.com/google/ksp/releases). KSP 2.3.12 ke atas butuh AGP 8.12 atau lebih baru.
- Pesan "SDK location not found": biasanya Android Studio membuat `local.properties` otomatis; atau atur SDK lewat *File > Project Structure*.
- File `gradlew` dan `gradle-wrapper.jar` tidak disertakan, tetapi Android Studio tidak membutuhkannya untuk Sync dan Run.

Ikon bawaan hanya sederhana; boleh diganti lewat `Klik kanan res > New > Image Asset`.

---

## 2. Alur kerja tim

Proyek ini sudah **bisa dijalankan sejak awal**: bagian ketua sudah jadi, sedangkan bagian anggota berupa kerangka sementara (layar bertuliskan "belum diisi" dengan tombol untuk menguji navigasi). Semua kerangka memiliki nama dan parameter yang sama dengan versi final, jadi kode anggota bisa disalin dalam urutan apa saja.

**Ketua**
1. Pastikan **Run** berhasil: muncul layar Beranda sementara dengan tiga tombol, dan tombol-tombol itu berpindah antarlayar.
2. Buat repositori GitHub (Private), push proyek ini ke branch `main`, lalu undang anggota di *Settings > Collaborators*.
3. Kirim ke tiap anggota: tautan repositori dan folder paket kodenya (`Kode_Anggota.zip`).

**Tiap anggota** (detail di `PETUNJUK.md` masing-masing)
1. Clone repositori, buat branch sendiri, salin kode ke file bagiannya, jalankan dan uji.
2. Kerjakan tugas tambahan, commit atas nama sendiri, push, buat Pull Request.

**Ketua menggabungkan:** review dan merge Pull Request satu per satu. Karena tiap anggota mengubah file yang berbeda, nyaris tidak ada konflik. Setelah semua masuk: Run, jalankan skenario uji, lalu buat APK.

## 3. Pembagian bagian

| Anggota | Bagian | File | Status awal di proyek ini |
|---|---|---|---|
| **Teuku Fajar Rizki** (ketua) | Fondasi dan integrasi | `MainActivity`, `UangSakuKuApp`, `AppNavigation`, `AppViewModelProvider`, `util/Format.kt`, `util/Logika.kt`, `components/PesanKeadaan`, `strings.xml`, file Gradle, manifest, ikon sementara | **Sudah jadi** |
| Agil Adinda Riza | Lapisan data | `data/*` (5 file) | Kerangka |
| Tara Rosita | Layar Beranda | `ui/home/*`, `components/BelanjaItem`, `components/RingkasanCard` | Kerangka |
| Syarifah Alya Ramatillah | Form dan Detail | `ui/form/*`, `ui/detail/*` | Kerangka |
| Rani Dhairi Ummayyah Maha | Tema, Pengaturan, unit test | `ui/theme/*`, `ui/settings/*`, `LogikaTest` | Kerangka |

**Tugas ketua yang masih tersisa:** GitHub, mengelola Pull Request, APK release bertanda tangan (+2), Clean Project dan zip kode, laporan (gabungan), video, dan pengumpulan di Classroom. File `ui/components/LayarSementara.kt` boleh dihapus setelah semua layar asli terpasang.

## 4. Pemetaan ke syarat minimal panduan (Tabel 4)

| No | Syarat | Dipenuhi oleh |
|----|--------|---------------|
| 1 | Compose, tanpa XML layout | Semua layar di `ui/*` memakai Compose |
| 2 | ≥3 layar + Navigation + argumen id | Beranda, Detail (`detail/{id}`), Form tambah/ubah (`form?id=`), Pengaturan – `ui/navigation/AppNavigation.kt` |
| 3 | LazyColumn + item reusable | `HomeScreen` + `components/BelanjaItem.kt` |
| 4 | Interaksi + validasi | Formulir tambah/ubah (nama & harga wajib, harga > 0), pencarian barang, input uang saku |
| 5 | ViewModel + UiState, aman diputar | `HomeViewModel`, `DetailViewModel`, `FormViewModel`, `SettingsViewModel` |
| 6 | Room tambah/ubah/hapus, data tetap | `data/Belanja`, `BelanjaDao`, `AppDatabase` |
| 7 | Keadaan kosong & gagal | `PesanKeadaan` (kosong, hasil cari kosong, gagal + tombol Coba lagi, loading) |
| 8 | Material 3, tema sendiri, mode gelap, AlertDialog | `ui/theme/*`, pilihan tema di Pengaturan, dialog hapus (Detail & Pengaturan) |
| 9 | Siap rilis | Nama & ikon sendiri, applicationId, versionName (Langkah 3 & 6) |

**Nilai tambah (maks. 10 poin) yang sudah tersedia di kode:**
- DataStore (+2): uang saku & mode tema
- Intent implisit (+2): tombol Bagikan di layar Detail
- Unit test (+2): `LogikaTest.kt` (jalankan: klik kanan file > Run)

**Yang masih harus dikerjakan tim:**
- GitHub dengan commit dari **semua anggota** (+3)
- APK release bertanda tangan keystore sendiri (+2): `Build > Generate Signed App Bundle / APK > APK > Create new keystore`. **Simpan file keystore & passwordnya baik-baik.**

---

## 5. Jadwal sisa waktu (hari ini Sabtu 28 Nov; tenggat Minggu 6 Des 2026, 23.59 WIB)

| Tanggal | Target |
|---------|--------|
| 28–29 Nov | Proyek berjalan di emulator/HP; semua fitur wajib berfungsi; push ke GitHub |
| 30 Nov–2 Des | Perbaikan bug, uji di HP asli (mode gelap, putar layar, mode pesawat), ikon, tangkapan layar terang & gelap |
| 3 Des | Build APK (debug/release), tes pasang di HP, isi tabel 10 skenario uji |
| 4 Des | Rekam video (10–15 menit, semua anggota tampil), unggah YouTube (Unlisted) |
| 5 Des | Laporan PDF final (Times New Roman 12, spasi 1,5, 10–20 hlm), Clean Project + zip kode |
| 6 Des | Cadangan waktu – **unggah ke Classroom sebelum malam** |

Berkas yang dikumpulkan: `UAS_PBM_Kel5_Laporan.pdf`, `UAS_PBM_Kel5_Kode.zip`, `UAS_PBM_Kel5_UangSakuKu.apk`, tautan YouTube.
Judul video: `UAS PBM 2026 Kelompok 5 - UangSakuKu`

> Panduan mewajibkan **deklarasi AI** di laporan. Cantumkan secara jujur bahwa AI dipakai untuk membantu menyusun kerangka kode, dan tuliskan bagian apa saja yang kalian ubah/uji sendiri.

---

## 6. Contoh 10 skenario uji (isi kolom "hasil aktual" setelah mencoba di HP)

| No | Skenario | Langkah | Hasil yang diharapkan |
|----|----------|---------|-----------------------|
| 1 | Buka aplikasi pertama kali | Install, buka | Tampil keadaan kosong "Belum ada catatan belanja"; sisa = Rp 0 |
| 2 | Atur uang saku | Pengaturan > isi 500000 > Simpan | Snackbar "Uang saku disimpan"; Beranda menampilkan Rp 500.000 |
| 3 | Tambah belanja valid | + > "Nasi goreng", 15000 > Simpan | Item muncul; total keluar Rp 15.000; sisa Rp 485.000 |
| 4 | Validasi nama kosong | + > kosongkan nama, harga 5000 > Simpan | Pesan galat di kolom nama; data tidak tersimpan |
| 5 | Validasi harga 0 / kosong | + > nama diisi, harga 0 > Simpan | Pesan "Harga harus lebih dari 0" |
| 6 | Ubah catatan | Ketuk item > Ubah > ganti harga > Simpan | Detail & ringkasan terhitung ulang |
| 7 | Hapus catatan | Detail > Hapus > konfirmasi | Dialog muncul; setelah Hapus kembali ke Beranda, total berkurang |
| 8 | Batal hapus | Detail > Hapus > Batal | Dialog tertutup, data tetap ada |
| 9 | Pencarian | Ketik "nasi" di kolom cari | Hanya barang cocok tampil; kata acak → "Barang tidak ditemukan" |
| 10 | Pengeluaran melebihi uang saku | Uang saku 10000, tambah belanja 20000 | Sisa negatif berwarna merah + peringatan |
| 11 | Mode gelap | Pengaturan > Gelap | Seluruh layar berganti tema gelap, terbaca jelas |
| 12 | Putar layar | Isi form setengah > putar HP | Isi form tidak hilang |
| 13 | Data tetap ada | Tutup aplikasi dari recent apps > buka lagi | Catatan & uang saku masih ada |
| 14 | Hapus semua | Pengaturan > Hapus semua catatan > Hapus | Beranda kembali kosong |

(Panduan minta minimal 10; ada 14 supaya aman.)

---

## 7. Struktur paket

```
com.kelompok5.uangsakuku
├── MainActivity.kt, UangSakuKuApp.kt
├── data/      Belanja, BelanjaDao, AppDatabase, BelanjaRepository, PengaturanRepository
├── util/      Format.kt, Logika.kt
└── ui/
    ├── AppViewModelProvider.kt
    ├── navigation/  AppNavigation.kt
    ├── theme/       Color, Type, Theme
    ├── components/  BelanjaItem, RingkasanCard, PesanKeadaan
    ├── home/ detail/ form/ settings/   (Screen + ViewModel)
```

Diagram lapisan untuk laporan: **UI (Composable) → ViewModel (UiState) → Repository → Room DAO / DataStore**.

## 7. Sumber kode
Pola `AppViewModelProvider` (viewModelFactory + initializer) mengikuti codelab resmi Google *Android Basics with Compose* (Inventory app). Cantumkan di komentar dan daftar pustaka laporan sesuai panduan.

## 8. Catatan kontribusi dan deklarasi AI

- Kerangka kode disusun dengan bantuan AI (Claude, Anthropic). Panduan UAS mewajibkan **deklarasi AI** di laporan, jadi cantumkan hal ini dengan jujur beserta bagian apa saja yang diubah, ditambah, dan diuji sendiri oleh tiap anggota.
- Tabel **Kontribusi anggota** (nama, NIM, peran, bagian kode, persentase) harus sesuai kenyataan. Nilai individu dapat disesuaikan dari tabel itu.
- Di video, tiap anggota menjelaskan bagiannya tanpa membaca. Gunakan bagian "Latihan" di `PETUNJUK.md` masing-masing.
- Pertimbangkan bertanya ke dosen mengenai batasan penggunaan AI dan bagian laporan tempat deklarasinya ditulis.
