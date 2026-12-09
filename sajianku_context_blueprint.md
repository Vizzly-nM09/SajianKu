# PROJECT CONTEXT: SAJIANKU (APLIKASI FOOD GALLERY)

Dokumen ini adalah *Single Source of Truth* untuk aplikasi Android native berbahasa **Java** proyek UAS Pemrograman Mobile (Studi Kasus: Food Gallery).

---

## 1. IDENTITAS & TUJUAN APLIKASI
- **Nama Aplikasi:** `SajianKu` (Subtitle: `Koleksi Resep Komunitas`)
- **Deskripsi:** Aplikasi galeri resep makanan lokal untuk komunitas kuliner dengan sistem Dual Theme dan eksplorasi kategori.
- **Target Platform:** Android Native (Java, XML Views, Material 3).
- **Sumber Data:** 100% Data Lokal (Java static repository, resource drawable lokal, dan `SharedPreferences` untuk tema serta bookmark favorit).
- **Jumlah Halaman Utama:** 2 Activity
  1. `MainActivity`: Daftar resep dalam **Staggered Grid 2 kolom vertikal**, pencarian real-time, filter chip kategori (`Semua`, `Disimpan`, `Nusantara`, `Sarapan`, `Internasional`), toggle tema Light/Dark, simpan favorit cepat, dan *empty state* kontekstual dengan animasi fade-in `300ms`.
  2. `DetailActivity`: Halaman detail resep lengkap dengan **foto zoomable** (pinch-to-zoom, pan, double-tap, dan tombol *Reset Zoom* kontekstual), tombol simpan favorit, serta tombol bagikan resep (*Share*).

---

## 2. ATURAN KERJA & KONVENSI WAJIB
1. **Package Aktual:** `com.example.aplikasifoodgallery` (AGP `9.5.3`, `compileSdk 37`, `minSdk 24`, `targetSdk 37`).
2. **Dependensi Standar AndroidX:** `androidx.recyclerview:recyclerview`, `androidx.cardview:cardview`, `com.google.android.material:material`, `androidx.appcompat:appcompat`, `androidx.constraintlayout:constraintlayout`.
3. **Konvensi Penamaan Wajib (Sesuai Lembar Soal UAS):**
   - Nama list data aktif di `MainActivity`: `recipeList`
   - Nama view status kosong di `MainActivity`: `emptyStateView`
   - Nama method pengatur status kosong: `checkEmptyState()`
   - Layout item card resep: `res/layout/item_recipe_card.xml` menggunakan `androidx.cardview.widget.CardView`

---

## 3. PALET WARNA RESMI ("REMPAH & DAUN PANDAN")
Palet menggunakan 2 warna inti + 1 aksen terukur dan mendukung mode terang serta mode gelap dengan kontras WCAG AA terverifikasi:

### Mode Terang (`res/values/colors.xml`)
| Token | Hex | Kegunaan |
|---|---|---|
| `colorPrimary` | `#1B4D3E` | AppBar utama, chip kategori terpilih |
| `colorPrimaryDark` | `#12352B` | Status bar |
| `colorOnPrimary` | `#FFFFFF` | Teks dan ikon di atas AppBar |
| `colorAccent` | `#B84A27` | Tombol pemulihan empty state, ikon bookmark aktif, nomor langkah |
| `colorOnAccent` | `#FFFFFF` | Teks di atas tombol aksen dan nomor langkah |
| `colorSecondaryContainer` | `#E6F0EC` | Latar pill kategori di kartu dan halaman detail |
| `colorOnSecondaryContainer` | `#1B4D3E` | Teks pill kategori |
| `colorBackground` | `#FAF7F2` | Latar belakang utama layar (Kertas Resep Hangat) |
| `colorSurface` | `#FFFFFF` | Permukaan `CardView`, kolom pencarian, dan kartu detail |
| `colorTextPrimary` | `#1F1D1A` | Judul resep dan isi teks utama |
| `colorTextSecondary` | `#5C554E` | Nama kreator, estimasi waktu, hint pencarian |
| `colorOutline` | `#7A726A` | Garis tepi kolom pencarian dan chip |
| `colorDivider` | `#E4DDD3` | Garis pemisah antar seksi |

### Mode Gelap (`res/values-night/colors.xml`)
| Token | Hex | Kegunaan |
|---|---|---|
| `colorPrimary` | `#163D31` | AppBar malam |
| `colorPrimaryDark` | `#0D261E` | Status bar malam |
| `colorOnPrimary` | `#F5F0E6` | Teks dan ikon di atas AppBar malam |
| `colorAccent` | `#F08C69` | Aksen terakota hangat di latar gelap |
| `colorOnAccent` | `#121715` | Teks di atas tombol aksen dan nomor langkah |
| `colorSecondaryContainer` | `#243830` | Latar pill kategori mode gelap |
| `colorOnSecondaryContainer` | `#9FE3C4` | Teks pill kategori mode gelap |
| `colorChipSelectedBg` | `#6FD0A8` | Latar chip kategori terpilih di mode gelap |
| `colorChipSelectedText` | `#121715` | Teks chip kategori terpilih di mode gelap |
| `colorBackground` | `#121715` | Latar belakang utama mode gelap |
| `colorSurface` | `#1C2420` | Permukaan `CardView`, kolom pencarian, dan kartu detail |
| `colorTextPrimary` | `#F5F0E6` | Judul resep dan isi teks utama |
| `colorTextSecondary` | `#B8C4BE` | Nama kreator, estimasi waktu, hint pencarian |
| `colorOutline` | `#768A80` | Garis tepi kolom pencarian dan chip |
| `colorDivider` | `#2C3832` | Garis pemisah antar seksi |

---

## 4. SPESIFIKASI ARSITEKTUR & FILE IMPLEMENTASI
1. `model/Recipe.java`: Model data `Serializable` berisi `id`, `title`, `author`, `category`, `prepTime`, `difficulty`, `imageResId`, `imageHeightDp`, `description`, `ingredients`, `steps`.
2. `data/RecipeRepository.java`: 12 resep lokal terklasifikasi seimbang (`Nusantara`, `Sarapan`, `Internasional`) dengan variasi tinggi gambar (`155dp` hingga `235dp`) dan aset foto `.jpg` lokal dari Wikimedia Commons.
3. `data/UserPreferences.java`: Penyimpanan `SharedPreferences` untuk status tema (Light/Dark) dan daftar ID resep favorit.
4. `ui/ZoomableImageView.java`: Custom `AppCompatImageView` dengan `ScaleGestureDetector` (`1.0f` hingga `4.0f`), pan dengan *bounds clamping*, *double-tap* zoom/reset, `requestDisallowInterceptTouchEvent`, dan `OnZoomChangeListener`.
5. `adapter/RecipeAdapter.java`: Adapter `RecyclerView` dengan penyesuaian tinggi gambar dinamis, `contentDescription` dinamis, dan tombol bookmark per kartu.
6. `MainActivity.java`: *StaggeredGridLayoutManager(2, VERTICAL)*, filter kombinatif (kata kunci + kategori/favorit), toggle tema, penghitung hasil nyata, dan `checkEmptyState()` fade-in `300ms`.
7. `DetailActivity.java`: Validasi `Intent` aman, kontrol *Back*, *Bookmark*, *Share* (`Intent.ACTION_SEND`), tombol *Reset Zoom* kontekstual, serta tampilan bahan dan langkah bernomor.
