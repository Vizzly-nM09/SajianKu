# LEMBAR JAWABAN STUDI KASUS UAS PEMROGRAMAN MOBILE
**Nama Aplikasi:** SajianKu (Food Gallery: Galeri Resep Makanan Komunitas)
**Platform:** Android Native (Java & XML)
**Sumber Data:** Data Lokal & Preferensi Perangkat (`SharedPreferences`)

---

## a. Identifikasi 2 Prinsip UI dan 2 Prinsip UX yang Paling Relevan (20 Poin)

### 2 Prinsip UI (*User Interface*)
1. **Hierarki Visual (*Visual Hierarchy*)**
   - **Alasan & Kaitan Fitur:** Aplikasi galeri resep mengandalkan daya tarik visual hidangan. Pada daftar resep *Staggered Grid* 2 kolom (`item_recipe_card.xml`), foto hidangan menempati porsi teratas kartu dengan tombol simpan cepat di sudut atas berlatar *scrim* kontras, diikuti pill kategori dan estimasi durasi, lalu judul resep (`15sp`, *bold*) dan nama kreator (`12sp`). Hierarki ini menuntun mata pengguna memindai foto masakan terlebih dahulu sebelum membaca metadata.
2. **Konsistensi Sistem & Keterbacaan Lintas Tema (*Theme Consistency & Readability*)**
   - **Alasan & Kaitan Fitur:** Seluruh komponen di `MainActivity` dan `DetailActivity` mengikuti sistem token warna **Rempah & Daun Pandan** pada mode terang (`#FAF7F2` / `#FFFFFF`) dan mode gelap (`#121715` / `#1C2420`) yang seluruh pasangannya terverifikasi memenuhi kontras WCAG AA (`>= 4.5:1` untuk teks normal). Radius sudut kartu (`14dp`), spasi kelipatan `4dp/8dp`, dan ukuran sentuh minimum `48dp` menjaga keterbacaan serta kenyamanan sentuhan di kedua tema.

### 2 Prinsip UX (*User Experience*)
1. **Umpan Balik Sistem & Status Kosong Kontekstual (*Visibility of System Status & Contextual Empty States*)**
   - **Alasan & Kaitan Fitur:** Ketika pengguna mengetik kata kunci pencarian atau membuka tab filter `Disimpan` yang belum berisi resep, layar tidak dibiarkan kosong membingungkan. Aplikasi menampilkan `emptyStateView` secara halus melalui animasi *fade-in* `300ms` dengan pesan kontekstual sesuai kondisi (hasil pencarian kosong vs belum ada resep tersimpan) serta tombol aksi tunggal (`Reset Pencarian` atau `Lihat Semua Resep`) untuk memulihkan tampilan dalam satu ketukan.
2. **Kontrol Pengguna & Manipulasi Langsung (*User Control & Direct Manipulation*)**
   - **Alasan & Kaitan Fitur:** Pada halaman detail resep (`DetailActivity`), pengguna dapat memeriksa tekstur masakan melalui gestur **pinch-to-zoom** (`1.0x` hingga `4.0x`), menggeser foto (*pan*), serta mengetuk dua kali atau menekan tombol kontekstual **Reset Zoom** yang otomatis muncul saat foto diperbesar. Tersedia pula tombol **Toggle Tema**, **Simpan Favorit**, dan **Bagikan Resep** sehingga pengguna memiliki kendali penuh atas kenyamanan membaca dan berbagi resep.

---

## b. Penentuan Palet Warna Aplikasi Food Gallery: SajianKu (20 Poin)

Palet dirancang menggunakan konsep kuliner Nusantara **Rempah & Daun Pandan** yang membatasi warna inti ke dalam 2 warna utama dan 1 aksen terukur agar warna alami foto makanan tetap menonjol serta mendukung Mode Terang (*Warm Light*) dan Mode Gelap (*Forest Night*):

| Peran Warna | Nama Token | Mode Terang (Light) | Mode Gelap (Dark) | Alasan Pemilihan & Kontras |
|---|---|---|---|---|
| **Primary** | `colorPrimary` | `#1B4D3E` (Deep Pandan) | `#163D31` (Deep Forest Night) | Hijau pandan tua memberi identitas kuliner Nusantara yang khas dan elegan pada AppBar (`9.64:1` Light, `10.59:1` Dark terhadap teks header). |
| **Primary Dark** | `colorPrimaryDark` | `#12352B` | `#0D261E` | Variasi lebih gelap untuk *status bar* agar ikon sistem tetap tajam dan memiliki kedalaman visual. |
| **Accent** | `colorAccent` | `#B84A27` (Terakota Kayu Manis) | `#F08C69` (Warm Terracotta) | Satu warna aksen hangat yang menggugah selera khusus untuk tombol pemulihan *empty state*, ikon favorit aktif, dan nomor langkah memasak (`5.19:1` Light, `7.47:1` Dark). |
| **Secondary Container** | `colorSecondaryContainer` | `#E6F0EC` | `#243830` | Latar lembut bernuansa daun pandan untuk *badge* kategori agar kontras teksnya tetap tinggi (`8.28:1` Light, `8.47:1` Dark). |
| **Background** | `colorBackground` | `#FAF7F2` (Kertas Resep Hangat) | `#121715` (Charcoal Forest) | Latar hangat netral yang tidak menyilaukan mata dan menjaga akurasi visual foto hidangan. |
| **Surface** | `colorSurface` | `#FFFFFF` | `#1C2420` | Permukaan `CardView`, kolom pencarian, dan kartu seksi bahan/langkah memasak. |
| **Text Primary** | `colorTextPrimary` | `#1F1D1A` (Espresso Charcoal) | `#F5F0E6` (Warm Ivory) | Kontras sangat tinggi terhadap permukaan kartu (`16.81:1` Light, `13.98:1` Dark) untuk judul dan langkah resep. |
| **Text Secondary** | `colorTextSecondary` | `#5C554E` | `#B8C4BE` | Digunakan pada nama kreator, durasi memasak, dan *hint* pencarian tanpa bersaing dengan judul utama (`7.33:1` Light, `8.83:1` Dark). |

---

## c. Kode XML Layout Item Card Resep (`res/layout/item_recipe_card.xml`) (20 Poin)

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.cardview.widget.CardView xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@+id/cardRecipe"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_margin="6dp"
    android:clickable="true"
    android:focusable="true"
    android:foreground="?attr/selectableItemBackground"
    app:cardBackgroundColor="@color/colorSurface"
    app:cardCornerRadius="14dp"
    app:cardElevation="2dp"
    app:cardUseCompatPadding="true">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical">

        <FrameLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content">

            <ImageView
                android:id="@+id/ivRecipePhoto"
                android:layout_width="match_parent"
                android:layout_height="180dp"
                android:adjustViewBounds="true"
                android:contentDescription="@string/cd_recipe_photo_format"
                android:scaleType="centerCrop" />

            <ImageButton
                android:id="@+id/ibCardBookmark"
                android:layout_width="48dp"
                android:layout_height="48dp"
                android:layout_gravity="top|end"
                android:layout_margin="4dp"
                android:background="@drawable/bg_bookmark_scrim"
                android:contentDescription="@string/cd_bookmark_save"
                android:padding="13dp"
                android:scaleType="fitCenter"
                android:src="@drawable/ic_bookmark_outline"
                app:tint="@color/colorBookmarkInactiveIcon" />
        </FrameLayout>

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:padding="12dp">

            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:gravity="center_vertical"
                android:orientation="horizontal">

                <TextView
                    android:id="@+id/tvCardCategory"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:background="@drawable/bg_badge_category"
                    android:paddingHorizontal="8dp"
                    android:paddingVertical="3dp"
                    android:textColor="@color/colorOnSecondaryContainer"
                    android:textSize="11sp"
                    android:textStyle="bold" />

                <Space
                    android:layout_width="0dp"
                    android:layout_height="wrap_content"
                    android:layout_weight="1" />

                <TextView
                    android:id="@+id/tvCardPrepTime"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:textColor="@color/colorTextSecondary"
                    android:textSize="11sp" />
            </LinearLayout>

            <TextView
                android:id="@+id/tvRecipeTitle"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="8dp"
                android:ellipsize="end"
                android:maxLines="2"
                android:textColor="@color/colorTextPrimary"
                android:textSize="15sp"
                android:textStyle="bold" />

            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="6dp"
                android:gravity="center_vertical"
                android:orientation="horizontal">

                <ImageView
                    android:id="@+id/ivAuthorIcon"
                    android:layout_width="14dp"
                    android:layout_height="14dp"
                    android:layout_marginEnd="6dp"
                    android:contentDescription="@string/cd_author_icon"
                    android:src="@drawable/ic_chef_camera"
                    app:tint="@color/colorTextSecondary" />

                <TextView
                    android:id="@+id/tvRecipeAuthor"
                    android:layout_width="0dp"
                    android:layout_height="wrap_content"
                    android:layout_weight="1"
                    android:ellipsize="end"
                    android:maxLines="1"
                    android:textColor="@color/colorTextSecondary"
                    android:textSize="12sp" />
            </LinearLayout>
        </LinearLayout>
    </LinearLayout>

</androidx.cardview.widget.CardView>
```

---

## d. Kode Java Inisialisasi `RecyclerView` dengan `StaggeredGridLayoutManager` (20 Poin)

```java
private RecyclerView recyclerView;
private RecipeAdapter recipeAdapter;
private final List<Recipe> allRecipes = new ArrayList<>();
private final List<Recipe> recipeList = new ArrayList<>();

private void setupRecyclerView() {
    StaggeredGridLayoutManager layoutManager =
            new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
    layoutManager.setGapStrategy(
            StaggeredGridLayoutManager.GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS
    );
    recyclerView.setLayoutManager(layoutManager);
    recyclerView.setHasFixedSize(false);

    allRecipes.clear();
    allRecipes.addAll(RecipeRepository.getRecipes());
    recipeList.clear();
    recipeList.addAll(allRecipes);

    recipeAdapter = new RecipeAdapter(
            this,
            recipeList,
            userPreferences,
            new RecipeAdapter.OnRecipeActionListener() {
                @Override
                public void onRecipeClick(Recipe recipe) {
                    Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                    intent.putExtra(DetailActivity.EXTRA_RECIPE, recipe);
                    startActivity(intent);
                }

                @Override
                public void onBookmarkToggle(Recipe recipe, int position) {
                    boolean saved = userPreferences.toggleBookmark(recipe.getId());
                    Toast.makeText(
                            MainActivity.this,
                            saved ? R.string.toast_saved : R.string.toast_unsaved,
                            Toast.LENGTH_SHORT
                    ).show();
                    if (activeFilterMode == FilterMode.SAVED && !saved) {
                        applyFilters();
                    } else {
                        recipeAdapter.notifyItemChanged(position);
                    }
                }
            }
    );
    recyclerView.setAdapter(recipeAdapter);
    updateResultCount();
    checkEmptyState();
}
```

---

## e. Implementasi Method `checkEmptyState()` dengan Animasi Fade-In 300ms (20 Poin)

```java
private void checkEmptyState() {
    if (recipeList == null || recipeList.isEmpty()) {
        emptyStateView.animate().cancel();
        recyclerView.setVisibility(View.GONE);
        if (emptyStateView.getVisibility() != View.VISIBLE) {
            emptyStateView.setAlpha(0f);
            emptyStateView.setVisibility(View.VISIBLE);
            emptyStateView.animate()
                    .alpha(1f)
                    .setDuration(300)
                    .start();
        }
    } else {
        emptyStateView.animate().cancel();
        emptyStateView.setVisibility(View.GONE);
        emptyStateView.setAlpha(0f);
        recyclerView.setVisibility(View.VISIBLE);
    }
}
```
