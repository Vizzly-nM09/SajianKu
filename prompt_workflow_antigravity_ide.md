# PANDUAN & PROMPT WORKFLOW ANTIGRAVITY IDE (SAJIANKU)

Simpan file `CONTEXT.md` di root folder proyek Android Studio kamu (sejajar dengan `settings.gradle` / `app/`). Jalankan prompt di bawah secara **berurutan per tahap** di Antigravity IDE agar hasilnya presisi, tidak halusinasi, dan langsung sukses di-build di Android Studio.

---

## TAHAP 0 — Quick Sanity Check (Menggunakan Skill `grill-me`)
*Tujuan: Memastikan agent membaca struktur proyek Empty Views Activity kamu sebelum merencanakan apa pun, tanpa terjebak tanya-jawab terlalu panjang.*

> **Copy-paste ke Antigravity IDE:**
```text
Bacalah file CONTEXT.md dan inspeksi struktur proyek Android Studio di folder ini (app/build.gradle atau app/build.gradle.kts, gradle/libs.versions.toml jika ada, AndroidManifest.xml, dan MainActivity.java).

Gunakan skill `grill-me`, tetapi BATASI maksimal 3–4 pertanyaan paling krusial saja terkait kondisi aktual workspace ini (misalnya: apakah saya sudah memasukkan foto makanan ke res/drawable, dan konfirmasi dependensi Gradle). Jangan menulis atau mengubah kode apa pun dulu.
```

---

## TAHAP 1 — Arsitektur & Rencana Implementasi (Menggunakan Skill `plan`)
*Tujuan: Mengunci daftar file, struktur package aktual, dan urutan pembuatan kode.*

> **Copy-paste setelah menjawab pertanyaan Tahap 0:**
```text
Gunakan skill `plan` untuk menyusun rencana implementasi lengkap aplikasi SajianKu berdasarkan CONTEXT.md dan struktur proyek aktual yang sudah kamu inspeksi.

Pastikan rencana mencakup:
1. Daftar eksak file Java, XML layout, drawable, dan values yang akan dibuat/dimodifikasi menggunakan package name asli proyek ini.
2. Cek dependensi RecyclerView dan CardView di file Gradle tanpa mengubah versi AGP/SDK.
3. Strategi aset gambar lokal agar build langsung berhasil tanpa error R.drawable yang hilang.
4. Verifikasi bahwa penamaan `item_recipe_card.xml`, `recipeList`, `emptyStateView`, dan method `checkEmptyState()` (fade-in 300ms) sesuai persis dengan CONTEXT.md.

Tunggu persetujuan saya sebelum mengeksekusi rencana.
```

---

## TAHAP 2 — Implementasi Core Resources, Model & Data Lokal (Menggunakan Skill `antislop`)
*Tujuan: Membangun fondasi warna, drawable, model data, dan 8 resep kuliner lokal yang realistis.*

> **Copy-paste setelah menyetujui Plan:**
```text
Plan disetujui. Eksekusi Fase 1 terlebih dahulu dengan menerapkan standar skill `antislop`:
1. Verifikasi/tambahkan dependensi `recyclerview` dan `cardview` bila belum ada di Gradle (tanpa mengubah konfigurasi AGP/SDK/wrapper).
2. Update `res/values/colors.xml`, `res/values/strings.xml`, dan `res/values/themes.xml` sesuai palet warna di CONTEXT.md (gunakan tema NoActionBar agar kita memakai Toolbar kustom berwarna `#F4511E`).
3. Buat drawable yang dibutuhkan (ikon pencarian, ikon clear, ikon chef/kamera, ikon empty state, background search bar rounded, serta placeholder drawable hidangan yang estetik jika foto raster belum ada).
4. Buat `model/Recipe.java` dan `data/RecipeRepository.java` berisi 8 resep makanan realistis dengan variasi `imageHeightDp` agar efek Staggered Grid 2 kolom terlihat jelas.

Berikan ringkasan file yang dibuat setelah selesai, lalu berhenti sebelum lanjut ke Fase 2.
```

---

## TAHAP 3 — Implementasi Layout XML, Adapter & `MainActivity` (Menggunakan Skill `antislop`)
*Tujuan: Membangun Halaman 1 (Daftar Resep Staggered Grid 2 kolom, Search real-time, dan `checkEmptyState()`).*

> **Copy-paste setelah Fase 1 selesai:**
```text
Lanjutkan ke Fase 2 dengan menerapkan skill `antislop` agar tampilan bersih, proporsional, dan selaras dengan mockup Food Gallery:
1. Buat `res/layout/item_recipe_card.xml` menggunakan `androidx.cardview.widget.CardView` (sudut membulat 12dp, gambar penuh di atas dengan `adjustViewBounds="true"`, judul max 2 baris `ellipsize="end"`, dan baris ikon + nama kreator).
2. Buat `res/layout/activity_main.xml` berisi Toolbar `SajianKu`, search bar rounded `"Cari makanan..."` dengan tombol clear, `RecyclerView`, dan `emptyStateView` (dengan tombol Reset Pencarian, default `gone`).
3. Buat `adapter/RecipeAdapter.java` yang mengatur tinggi gambar sesuai `imageHeightDp` masing-masing item dan menangani klik item.
4. Implementasikan `MainActivity.java`:
   - Inisialisasi `RecyclerView` dengan `StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)`.
   - Pencarian real-time (case-insensitive pada judul/kategori/kreator) menggunakan `TextWatcher`.
   - Implementasi method `checkEmptyState()` dengan animasi fade-in 300ms saat `recipeList` kosong (termasuk `.animate().cancel()` untuk mencegah race condition animasi) dan menyembunyikannya saat ada data.

Berhenti setelah Fase 2 selesai untuk saya review.
```

---

## TAHAP 4 — Implementasi `DetailActivity` & `ZoomableImageView` (Menggunakan Skill `antislop`)
*Tujuan: Membangun Halaman 2 (Detail Resep + Foto Zoomable Pinch-to-Zoom).*

> **Copy-paste setelah Fase 2 selesai:**
```text
Lanjutkan ke Fase 3 dengan menerapkan skill `antislop`:
1. Buat `ui/ZoomableImageView.java` (custom `AppCompatImageView` berbasis `ScaleGestureDetector` dan `Matrix`) dengan pinch-to-zoom 1.0x–4.0x, drag/pan saat ter-zoom, double-tap untuk reset zoom, serta penanganan `requestDisallowInterceptTouchEvent` agar mulus di dalam ScrollView.
2. Buat `res/layout/activity_detail.xml` yang menampilkan Toolbar dengan tombol Back, `ZoomableImageView` + label petunjuk zoom singkat, judul resep, nama kreator, badge kategori & waktu masak, deskripsi, daftar bahan, dan langkah memasak.
3. Implementasikan `DetailActivity.java` dengan null-check aman pada data `Intent`, dan daftarkan `DetailActivity` di `AndroidManifest.xml`.
4. Hubungkan klik item di `MainActivity.java` agar membuka `DetailActivity` dengan objek `Recipe` yang dipilih.
```

---

## TAHAP 5 — Audit Akhir & Checklist Build Android Studio
*Tujuan: Memastikan nol error compile sebelum menekan tombol Run di Android Studio.*

> **Copy-paste setelah Fase 3 selesai:**
```text
Lakukan audit akhir pada seluruh file Java dan XML yang sudah dibuat dengan menerapkan skill `antislop`:
1. Pastikan seluruh import, package name, ID view (`R.id.*`), dan resource (`R.drawable.*`, `R.color.*`, `R.string.*`) 100% cocok dan tidak ada reference yang hilang.
2. Pastikan tidak ada kode mati, teks placeholder generik, atau potensi NullPointerException.
3. Berikan daftar singkat cara mengganti drawable placeholder dengan foto makanan asli (.jpg/.webp) jika saya ingin mempercantik tampilan sebelum merekam video demo.
```

---

## CHECKLIST RUN & REKAM VIDEO DEMO DI ANDROID STUDIO
1. Buka proyek di **Android Studio** → klik **Sync Project with Gradle Files**.
2. Jalankan di Emulator / HP Android (USB Debugging) → pastikan APK ter-install tanpa crash.
3. **Alur rekaman video demo (durasi ideal 1–2 menit):**
   - Tunjukkan layar utama **SajianKu**: scroll naik-turun untuk memperlihatkan *Staggered Grid* 2 kolom dengan tinggi card bervariasi.
   - Ketik nama makanan di kolom `"Cari makanan..."` (misal `"Pizza"` atau `"Nasi"`) → tunjukkan hasil filter real-time.
   - Ketik kata acak (misal `"zzzz"`) → tunjukkan `emptyStateView` muncul halus dengan animasi fade-in 300ms, lalu klik *Reset Pencarian* atau hapus teks untuk kembali ke daftar resep.
   - Tap salah satu resep → masuk ke halaman Detail Resep → lakukan gestur **pinch-to-zoom** (di emulator: tahan `Ctrl` + drag mouse) pada foto makanan dan double-tap untuk reset, lalu scroll bahan & langkah memasak.