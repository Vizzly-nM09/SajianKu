# SajianKu (Aplikasi Food Gallery)

Aplikasi galeri resep makanan Android native berbahasa **Java** yang dibangun menggunakan **XML Views** dan **Material 3** untuk studi kasus Ujian Akhir Semester (UAS) Pemrograman Mobile. Seluruh data resep, ilustrasi hidangan, preferensi tema, dan daftar resep favorit berjalan sepenuhnya secara lokal di perangkat tanpa memerlukan koneksi internet atau server eksternal.

---

## Fitur Utama

1. **Galeri Resep Staggered Grid 2 Kolom (`MainActivity`)**
   - Menampilkan 12 resep lokal dengan variasi tinggi kartu gambar (`155dp` hingga `235dp`) menggunakan `StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)` dan `androidx.cardview.widget.CardView`.
2. **Pencarian Real-Time & Filter Kategori**
   - Filter kata kunci secara langsung (*case-insensitive*) berdasarkan judul hidangan, nama kreator, kategori, maupun daftar bahan.
   - Baris `ChipGroup` untuk menyaring kategori **Semua**, **Disimpan**, **Nusantara**, **Sarapan**, dan **Internasional**, dilengkapi penghitung jumlah resep aktif.
3. **Empty State Kontekstual dengan Animasi Fade-In 300ms**
   - Method `checkEmptyState()` menampilkan `emptyStateView` dengan transisi *fade-in* `300ms` ketika `recipeList` kosong (membedakan hasil pencarian kosong dengan koleksi favorit yang belum terisi) beserta tombol pemulihan cepat.
4. **Simpan Favorit & Dual Theme Persisten (`UserPreferences`)**
   - Menyimpan daftar resep favorit serta pilihan **Mode Terang** (*Kertas Resep Hangat*) dan **Mode Gelap** (*Forest Night*) menggunakan `SharedPreferences`.
5. **Halaman Detail & Foto Zoomable (`DetailActivity` & `ZoomableImageView`)**
   - Mendukung gestur *pinch-to-zoom* (`1.0x` hingga `4.0x`), *drag/pan* dengan batas area pandang, *double-tap* untuk zoom cepat atau reset, dan tombol kontekstual **Reset Zoom** yang muncul saat foto diperbesar.
   - Menampilkan deskripsi hidangan, daftar bahan terstruktur, langkah memasak bernomor urut, tombol simpan favorit, serta fitur bagikan resep melalui `Intent.ACTION_SEND`.

---

## Palet Warna: Rempah & Daun Pandan

Seluruh token warna pada `res/values/colors.xml` dan `res/values-night/colors.xml` dirancang agar foto hidangan menonjol dan memenuhi standar kontras WCAG AA:

| Token | Mode Terang (Light) | Mode Gelap (Dark) | Kegunaan |
|---|---|---|---|
| `colorPrimary` | `#1B4D3E` | `#163D31` | AppBar utama, chip kategori terpilih (Light) |
| `colorPrimaryDark` | `#12352B` | `#0D261E` | Status bar |
| `colorOnPrimary` | `#FFFFFF` | `#F5F0E6` | Teks dan ikon di atas AppBar |
| `colorAccent` | `#B84A27` | `#F08C69` | Tombol pemulihan *empty state*, ikon favorit aktif, penanda langkah |
| `colorSecondaryContainer` | `#E6F0EC` | `#243830` | Latar *badge* kategori |
| `colorOnSecondaryContainer` | `#1B4D3E` | `#9FE3C4` | Teks *badge* kategori |
| `colorBackground` | `#FAF7F2` | `#121715` | Latar belakang utama layar |
| `colorSurface` | `#FFFFFF` | `#1C2420` | Permukaan `CardView`, kolom pencarian, dan kartu detail |
| `colorTextPrimary` | `#1F1D1A` | `#F5F0E6` | Judul resep dan isi teks utama |
| `colorTextSecondary` | `#5C554E` | `#B8C4BE` | Nama kreator, durasi memasak, *hint* pencarian |

---

## Spesifikasi Teknis & Dependensi

- **Namespace / Package**: `com.example.aplikasifoodgallery`
- **Bahasa & Kompilasi**: Java 11 (`AGP 9.5.3`, `compileSdk 37`, `minSdk 24`, `targetSdk 37`)
- **Library AndroidX & Material** (dideklarasikan di `gradle/libs.versions.toml`):
  - `androidx.appcompat:appcompat:1.6.1`
  - `com.google.android.material:material:1.10.0`
  - `androidx.recyclerview:recyclerview:1.3.2`
  - `androidx.cardview:cardview:1.0.0`
  - `androidx.constraintlayout:constraintlayout:2.1.4`
  - `androidx.activity:activity-ktx:1.13.0`
  - `junit:junit:4.13.2` (unit test)

---

## Struktur Proyek

```text
AplikasiFoodGallery/
├── app/
│   ├── build.gradle.kts
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/example/aplikasifoodgallery/
│       │   │   ├── MainActivity.java
│       │   │   ├── DetailActivity.java
│       │   │   ├── adapter/RecipeAdapter.java
│       │   │   ├── data/RecipeRepository.java
│       │   │   ├── data/UserPreferences.java
│       │   │   ├── model/Recipe.java
│       │   │   └── ui/ZoomableImageView.java
│       │   └── res/
│       │       ├── color/ (selector_chip_bg.xml, selector_chip_text.xml)
│       │       ├── drawable/ (ikon UI, shape latar, dan 12 foto hidangan `.jpg`)
│       │       ├── layout/ (activity_main.xml, activity_detail.xml, item_recipe_card.xml)
│       │       ├── values/ (colors.xml, strings.xml, themes.xml)
│       │       └── values-night/ (colors.xml, themes.xml)
│       └── test/java/com/example/aplikasifoodgallery/
│           └── ExampleUnitTest.java
├── gradle/libs.versions.toml
├── jawaban_studi_kasus_uas_sajianku.md
└── sajianku_context_blueprint.md
```

---

## Cara Menjalankan di Android Studio

1. Buka folder `AplikasiFoodGallery` di **Android Studio**.
2. Klik **File > Sync Project with Gradle Files** dan tunggu proses sinkronisasi selesai.
3. Hubungkan perangkat Android melalui kabel USB (aktifkan **USB Debugging** pada perangkat) atau pilih Emulator Android.
4. Klik **Run** (`Shift+F10`) untuk memasang dan menjalankan aplikasi.
5. Untuk menjalankan unit test lokal:
   - Melalui terminal Android Studio: `./gradlew testDebugUnitTest`
   - Atau klik kanan pada `ExampleUnitTest.java` lalu pilih **Run 'ExampleUnitTest'**.

---

## Aset Foto Makanan

Seluruh 12 foto hidangan pada `app/src/main/res/drawable/` menggunakan gambar makanan asli berformat `.jpg` dari **Wikimedia Commons** (lisensi CC0 / CC BY / CC BY-SA) untuk kategori **Nusantara** (Nasi Goreng Kampung, Sate Ayam Madura, Rendang Daging Padang, Soto Betawi Kuah Susu), **Sarapan** (Avocado & Egg Toast, French Toast Kayu Manis, Bubur Ayam Komplit, Pancake Pisang Madu), dan **Internasional** (Hawaiian Chicken Pizza, Salmon Poke Bowl, Spaghetti Carbonara Klasik, Chicken Ramen Kuah Gurih).

