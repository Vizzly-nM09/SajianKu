package com.example.aplikasifoodgallery;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.example.aplikasifoodgallery.adapter.RecipeAdapter;
import com.example.aplikasifoodgallery.data.RecipeRepository;
import com.example.aplikasifoodgallery.data.UserPreferences;
import com.example.aplikasifoodgallery.model.Recipe;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Halaman utama SajianKu yang menampilkan galeri resep Staggered Grid 2 kolom,
 * filter kategori/favorit, pencarian real-time, toggle tema, dan empty state kontekstual.
 */
public class MainActivity extends AppCompatActivity {

    private static final String KEY_ACTIVE_FILTER_CHIP = "active_filter_chip";

    private enum FilterMode {
        ALL,
        SAVED,
        NUSANTARA,
        SARAPAN,
        INTERNASIONAL
    }

    private RecyclerView recyclerView;
    private RecipeAdapter recipeAdapter;
    private final List<Recipe> allRecipes = new ArrayList<>();
    private final List<Recipe> recipeList = new ArrayList<>();

    private View emptyStateView;
    private TextView tvEmptyTitle;
    private TextView tvEmptySubtitle;
    private TextView tvResultCount;
    private EditText etSearch;
    private ImageButton ibClearSearch;
    private ImageButton ibThemeToggle;
    private ChipGroup chipGroupCategory;
    private MaterialButton btnResetSearch;

    private UserPreferences userPreferences;
    private FilterMode activeFilterMode = FilterMode.ALL;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        userPreferences = new UserPreferences(this);
        userPreferences.applySavedTheme();

        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        bindViews();
        applyWindowInsets();
        restoreState(savedInstanceState);
        setupThemeToggle();
        setupRecyclerView();
        setupSearchAndFilter();
    }

    @Override
    protected void onResume() {
        super.onResume();
        applyFilters();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_ACTIVE_FILTER_CHIP, chipGroupCategory.getCheckedChipId());
    }

    @Override
    protected void onDestroy() {
        if (emptyStateView != null) {
            emptyStateView.animate().cancel();
        }
        super.onDestroy();
    }

    private void bindViews() {
        recyclerView = findViewById(R.id.rvRecipes);
        emptyStateView = findViewById(R.id.emptyStateView);
        tvEmptyTitle = findViewById(R.id.tvEmptyTitle);
        tvEmptySubtitle = findViewById(R.id.tvEmptySubtitle);
        tvResultCount = findViewById(R.id.tvResultCount);
        etSearch = findViewById(R.id.etSearch);
        ibClearSearch = findViewById(R.id.ibClearSearch);
        ibThemeToggle = findViewById(R.id.ibThemeToggle);
        chipGroupCategory = findViewById(R.id.chipGroupCategory);
        btnResetSearch = findViewById(R.id.btnResetSearch);
    }

    private void applyWindowInsets() {
        View rootView = findViewById(R.id.main);
        View headerContainer = findViewById(R.id.headerContainer);
        final int headerTopBase = headerContainer.getPaddingTop();
        final int headerLeft = headerContainer.getPaddingLeft();
        final int headerRight = headerContainer.getPaddingRight();
        final int headerBottom = headerContainer.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            Insets ime = insets.getInsets(WindowInsetsCompat.Type.ime());

            headerContainer.setPadding(
                    headerLeft,
                    headerTopBase + systemBars.top,
                    headerRight,
                    headerBottom
            );

            int bottomPadding = Math.max(systemBars.bottom, ime.bottom);
            v.setPadding(systemBars.left, 0, systemBars.right, bottomPadding);
            return insets;
        });
    }

    private void restoreState(Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            int checkedChipId = savedInstanceState.getInt(KEY_ACTIVE_FILTER_CHIP, R.id.chipAll);
            chipGroupCategory.check(checkedChipId);
            activeFilterMode = mapChipIdToFilterMode(checkedChipId);
        }
    }

    private void setupThemeToggle() {
        updateThemeToggleIcon();
        ibThemeToggle.setOnClickListener(v -> {
            boolean nextDark = !userPreferences.isDarkMode();
            userPreferences.setDarkMode(nextDark);
        });
    }

    private void updateThemeToggleIcon() {
        boolean isDark = userPreferences.isDarkMode();
        ibThemeToggle.setImageResource(isDark ? R.drawable.ic_light_mode : R.drawable.ic_dark_mode);
        ibThemeToggle.setContentDescription(getString(
                isDark ? R.string.cd_toggle_light_mode : R.string.cd_toggle_dark_mode
        ));
    }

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

    private void setupSearchAndFilter() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                ibClearSearch.setVisibility(s != null && s.length() > 0 ? View.VISIBLE : View.GONE);
                applyFilters();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        ibClearSearch.setOnClickListener(v -> etSearch.setText(""));

        chipGroupCategory.setOnCheckedStateChangeListener((group, checkedIds) -> {
            int checkedId = checkedIds.isEmpty() ? R.id.chipAll : checkedIds.get(0);
            activeFilterMode = mapChipIdToFilterMode(checkedId);
            applyFilters();
        });

        btnResetSearch.setOnClickListener(v -> {
            etSearch.setText("");
            chipGroupCategory.check(R.id.chipAll);
        });
    }

    private FilterMode mapChipIdToFilterMode(int chipId) {
        if (chipId == R.id.chipSaved) {
            return FilterMode.SAVED;
        }
        if (chipId == R.id.chipNusantara) {
            return FilterMode.NUSANTARA;
        }
        if (chipId == R.id.chipSarapan) {
            return FilterMode.SARAPAN;
        }
        if (chipId == R.id.chipInternasional) {
            return FilterMode.INTERNASIONAL;
        }
        return FilterMode.ALL;
    }

    private void applyFilters() {
        if (recipeAdapter == null) {
            return;
        }
        String query = etSearch.getText() == null
                ? ""
                : etSearch.getText().toString().trim().toLowerCase(Locale.ROOT);

        recipeList.clear();
        for (Recipe recipe : allRecipes) {
            if (!matchesFilterMode(recipe)) {
                continue;
            }
            if (!matchesQuery(recipe, query)) {
                continue;
            }
            recipeList.add(recipe);
        }

        recipeAdapter.notifyDataSetChanged();
        updateResultCount();
        updateEmptyStateCopy(query);
        checkEmptyState();
    }

    private boolean matchesFilterMode(Recipe recipe) {
        switch (activeFilterMode) {
            case SAVED:
                return userPreferences.isBookmarked(recipe.getId());
            case NUSANTARA:
                return RecipeRepository.CATEGORY_NUSANTARA.equals(recipe.getCategory());
            case SARAPAN:
                return RecipeRepository.CATEGORY_SARAPAN.equals(recipe.getCategory());
            case INTERNASIONAL:
                return RecipeRepository.CATEGORY_INTERNASIONAL.equals(recipe.getCategory());
            case ALL:
            default:
                return true;
        }
    }

    private boolean matchesQuery(Recipe recipe, String query) {
        if (query.isEmpty()) {
            return true;
        }
        if (recipe.getTitle().toLowerCase(Locale.ROOT).contains(query)
                || recipe.getAuthor().toLowerCase(Locale.ROOT).contains(query)
                || recipe.getCategory().toLowerCase(Locale.ROOT).contains(query)) {
            return true;
        }
        for (String ingredient : recipe.getIngredients()) {
            if (ingredient.toLowerCase(Locale.ROOT).contains(query)) {
                return true;
            }
        }
        return false;
    }

    private void updateResultCount() {
        tvResultCount.setText(getString(R.string.recipe_count_format, recipeList.size()));
    }

    private void updateEmptyStateCopy(String query) {
        boolean isSavedTabEmpty = activeFilterMode == FilterMode.SAVED && query.isEmpty();
        tvEmptyTitle.setText(isSavedTabEmpty
                ? R.string.empty_saved_title
                : R.string.empty_search_title);
        tvEmptySubtitle.setText(isSavedTabEmpty
                ? R.string.empty_saved_subtitle
                : R.string.empty_search_subtitle);
        btnResetSearch.setText(isSavedTabEmpty
                ? R.string.btn_explore_all
                : R.string.btn_reset_search);
    }

    /**
     * Menampilkan emptyStateView dengan animasi fade-in 300ms ketika recipeList kosong,
     * dan menyembunyikannya kembali saat data tersedia.
     */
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
}
