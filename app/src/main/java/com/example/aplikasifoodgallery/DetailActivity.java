package com.example.aplikasifoodgallery;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.ImageViewCompat;

import com.example.aplikasifoodgallery.data.UserPreferences;
import com.example.aplikasifoodgallery.model.Recipe;
import com.example.aplikasifoodgallery.ui.ZoomableImageView;
import com.google.android.material.button.MaterialButton;

import java.util.List;

/**
 * Halaman detail resep yang menampilkan foto zoomable, daftar bahan,
 * langkah memasak bernomor, fitur simpan favorit, dan bagikan resep.
 */
public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_RECIPE = "extra_recipe";

    private UserPreferences userPreferences;
    private Recipe recipe;
    private ImageButton ibDetailBookmark;
    private ZoomableImageView ivZoomablePhoto;
    private MaterialButton btnResetZoom;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        userPreferences = new UserPreferences(this);
        userPreferences.applySavedTheme();

        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detail);

        applyWindowInsets();

        recipe = extractRecipeFromIntent();
        if (recipe == null) {
            Toast.makeText(this, R.string.error_recipe_missing, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        setupHeaderActions();
        bindRecipeDetails();
    }

    private void applyWindowInsets() {
        View root = findViewById(R.id.detailRoot);
        View header = findViewById(R.id.detailHeader);
        final int baseTop = header.getPaddingTop();
        final int left = header.getPaddingLeft();
        final int right = header.getPaddingRight();
        final int bottom = header.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            header.setPadding(left, baseTop + systemBars.top, right, bottom);
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @SuppressWarnings("deprecation")
    private Recipe extractRecipeFromIntent() {
        Intent intent = getIntent();
        if (intent == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return intent.getSerializableExtra(EXTRA_RECIPE, Recipe.class);
        }
        Object extra = intent.getSerializableExtra(EXTRA_RECIPE);
        return extra instanceof Recipe ? (Recipe) extra : null;
    }

    private void setupHeaderActions() {
        ImageButton ibBack = findViewById(R.id.ibBack);
        ibDetailBookmark = findViewById(R.id.ibDetailBookmark);
        ImageButton ibDetailShare = findViewById(R.id.ibDetailShare);

        ibBack.setOnClickListener(v -> finish());

        updateBookmarkButton();
        ibDetailBookmark.setOnClickListener(v -> {
            boolean saved = userPreferences.toggleBookmark(recipe.getId());
            updateBookmarkButton();
            Toast.makeText(
                    this,
                    saved ? R.string.toast_saved : R.string.toast_unsaved,
                    Toast.LENGTH_SHORT
            ).show();
        });

        ibDetailShare.setOnClickListener(v -> shareRecipe());
    }

    private void updateBookmarkButton() {
        boolean isSaved = userPreferences.isBookmarked(recipe.getId());
        ibDetailBookmark.setImageResource(
                isSaved ? R.drawable.ic_bookmark_filled : R.drawable.ic_bookmark_outline
        );
        int tint = ContextCompat.getColor(
                this,
                isSaved ? R.color.colorBookmarkActiveIcon : R.color.colorOnPrimary
        );
        ImageViewCompat.setImageTintList(ibDetailBookmark, ColorStateList.valueOf(tint));
        ibDetailBookmark.setContentDescription(getString(
                isSaved ? R.string.cd_bookmark_remove : R.string.cd_bookmark_save
        ));
    }

    private void bindRecipeDetails() {
        TextView tvToolbarTitle = findViewById(R.id.tvToolbarTitle);
        ivZoomablePhoto = findViewById(R.id.ivDetailZoomablePhoto);
        btnResetZoom = findViewById(R.id.btnResetZoom);
        TextView tvCategory = findViewById(R.id.tvDetailCategory);
        TextView tvPrepTime = findViewById(R.id.tvDetailPrepTime);
        TextView tvDifficulty = findViewById(R.id.tvDetailDifficulty);
        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvAuthor = findViewById(R.id.tvDetailAuthor);
        TextView tvDescription = findViewById(R.id.tvDetailDescription);

        tvToolbarTitle.setText(recipe.getTitle());
        ivZoomablePhoto.setImageResource(recipe.getImageResId());
        ivZoomablePhoto.setContentDescription(
                getString(R.string.cd_recipe_photo_format, recipe.getTitle())
        );

        ivZoomablePhoto.setOnZoomChangeListener(scale ->
                btnResetZoom.setVisibility(scale > 1.05f ? View.VISIBLE : View.GONE)
        );
        btnResetZoom.setOnClickListener(v -> ivZoomablePhoto.resetZoom());

        tvCategory.setText(recipe.getCategory());
        tvPrepTime.setText(recipe.getPrepTime());
        tvDifficulty.setText(recipe.getDifficulty());
        tvTitle.setText(recipe.getTitle());
        tvAuthor.setText(getString(R.string.author_prefix, recipe.getAuthor()));
        tvDescription.setText(recipe.getDescription());

        populateIngredients(recipe.getIngredients());
        populateSteps(recipe.getSteps());
    }

    private void populateIngredients(List<String> ingredients) {
        LinearLayout container = findViewById(R.id.llIngredientsContainer);
        container.removeAllViews();

        int gapPx = dpToPx(8);
        int dotSizePx = dpToPx(7);
        int dotEndMarginPx = dpToPx(10);

        for (int i = 0; i < ingredients.size(); i++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.TOP);

            LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            if (i < ingredients.size() - 1) {
                rowParams.bottomMargin = gapPx;
            }
            row.setLayoutParams(rowParams);

            View bullet = new View(this);
            bullet.setBackgroundResource(R.drawable.bg_step_number);
            LinearLayout.LayoutParams bulletParams = new LinearLayout.LayoutParams(dotSizePx, dotSizePx);
            bulletParams.topMargin = dpToPx(7);
            bulletParams.setMarginEnd(dotEndMarginPx);
            bullet.setLayoutParams(bulletParams);

            TextView tvItem = new TextView(this);
            tvItem.setLayoutParams(new LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
            ));
            tvItem.setText(ingredients.get(i));
            tvItem.setTextColor(ContextCompat.getColor(this, R.color.colorTextPrimary));
            tvItem.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
            tvItem.setLineSpacing(dpToPx(2), 1f);

            row.addView(bullet);
            row.addView(tvItem);
            container.addView(row);
        }
    }

    private void populateSteps(List<String> steps) {
        LinearLayout container = findViewById(R.id.llStepsContainer);
        container.removeAllViews();

        int gapPx = dpToPx(12);
        int badgeSizePx = dpToPx(24);
        int badgeEndMarginPx = dpToPx(12);

        for (int i = 0; i < steps.size(); i++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.TOP);

            LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            if (i < steps.size() - 1) {
                rowParams.bottomMargin = gapPx;
            }
            row.setLayoutParams(rowParams);

            TextView tvNumber = new TextView(this);
            tvNumber.setLayoutParams(new LinearLayout.LayoutParams(badgeSizePx, badgeSizePx));
            ((LinearLayout.LayoutParams) tvNumber.getLayoutParams()).setMarginEnd(badgeEndMarginPx);
            tvNumber.setBackgroundResource(R.drawable.bg_step_number);
            tvNumber.setGravity(Gravity.CENTER);
            tvNumber.setText(String.valueOf(i + 1));
            tvNumber.setTextColor(ContextCompat.getColor(this, R.color.colorOnAccent));
            tvNumber.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
            tvNumber.setTypeface(null, android.graphics.Typeface.BOLD);

            TextView tvStep = new TextView(this);
            tvStep.setLayoutParams(new LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
            ));
            tvStep.setText(steps.get(i));
            tvStep.setTextColor(ContextCompat.getColor(this, R.color.colorTextPrimary));
            tvStep.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
            tvStep.setLineSpacing(dpToPx(3), 1f);

            row.addView(tvNumber);
            row.addView(tvStep);
            container.addView(row);
        }
    }

    private void shareRecipe() {
        StringBuilder ingredientsText = new StringBuilder();
        for (String item : recipe.getIngredients()) {
            ingredientsText.append("- ").append(item).append("\n");
        }

        StringBuilder stepsText = new StringBuilder();
        List<String> steps = recipe.getSteps();
        for (int i = 0; i < steps.size(); i++) {
            stepsText.append(i + 1).append(". ").append(steps.get(i)).append("\n");
        }

        String shareBody = getString(
                R.string.share_recipe_template,
                recipe.getTitle(),
                recipe.getCategory(),
                recipe.getPrepTime(),
                recipe.getAuthor(),
                recipe.getDescription(),
                ingredientsText.toString().trim(),
                stepsText.toString().trim()
        );

        Intent sendIntent = new Intent(Intent.ACTION_SEND);
        sendIntent.setType("text/plain");
        sendIntent.putExtra(Intent.EXTRA_SUBJECT, recipe.getTitle());
        sendIntent.putExtra(Intent.EXTRA_TEXT, shareBody);
        startActivity(Intent.createChooser(sendIntent, getString(R.string.share_chooser_title)));
    }

    private int dpToPx(int dp) {
        return Math.round(TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                dp,
                getResources().getDisplayMetrics()
        ));
    }
}

