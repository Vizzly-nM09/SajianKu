package com.example.aplikasifoodgallery.data;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatDelegate;

import java.util.HashSet;
import java.util.Set;

/**
 * Pengelola preferensi lokal untuk status tema (terang/gelap) dan daftar resep tersimpan.
 */
public final class UserPreferences {

    private static final String PREF_NAME = "sajianku_prefs";
    private static final String KEY_DARK_MODE = "dark_mode";
    private static final String KEY_BOOKMARKED_IDS = "bookmarked_recipe_ids";

    private final SharedPreferences prefs;

    public UserPreferences(Context context) {
        this.prefs = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean isDarkMode() {
        return prefs.getBoolean(KEY_DARK_MODE, false);
    }

    public void setDarkMode(boolean darkMode) {
        prefs.edit().putBoolean(KEY_DARK_MODE, darkMode).apply();
        applySavedTheme();
    }

    public void applySavedTheme() {
        int targetMode = isDarkMode()
                ? AppCompatDelegate.MODE_NIGHT_YES
                : AppCompatDelegate.MODE_NIGHT_NO;
        AppCompatDelegate.setDefaultNightMode(targetMode);
    }

    public boolean isBookmarked(int recipeId) {
        return getBookmarkedIds().contains(String.valueOf(recipeId));
    }

    /**
     * Mengubah status simpan resep dan mengembalikan status terbaru (true jika tersimpan).
     */
    public boolean toggleBookmark(int recipeId) {
        Set<String> updated = new HashSet<>(getBookmarkedIds());
        String key = String.valueOf(recipeId);
        boolean nowSaved;
        if (updated.contains(key)) {
            updated.remove(key);
            nowSaved = false;
        } else {
            updated.add(key);
            nowSaved = true;
        }
        prefs.edit().putStringSet(KEY_BOOKMARKED_IDS, updated).apply();
        return nowSaved;
    }

    public Set<String> getBookmarkedIds() {
        Set<String> stored = prefs.getStringSet(KEY_BOOKMARKED_IDS, null);
        return stored == null ? new HashSet<>() : new HashSet<>(stored);
    }
}

