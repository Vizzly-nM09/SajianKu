package com.example.aplikasifoodgallery.adapter;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.aplikasifoodgallery.R;
import com.example.aplikasifoodgallery.data.UserPreferences;
import com.example.aplikasifoodgallery.model.Recipe;

import java.util.List;

/**
 * Adapter RecyclerView untuk menampilkan daftar kartu resep pada Staggered Grid 2 kolom.
 */
public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder> {

    public interface OnRecipeActionListener {
        void onRecipeClick(Recipe recipe);
        void onBookmarkToggle(Recipe recipe, int position);
    }

    private final Context context;
    private final List<Recipe> recipes;
    private final UserPreferences userPreferences;
    private final OnRecipeActionListener listener;

    public RecipeAdapter(
            Context context,
            List<Recipe> recipes,
            UserPreferences userPreferences,
            OnRecipeActionListener listener
    ) {
        this.context = context;
        this.recipes = recipes;
        this.userPreferences = userPreferences;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_recipe_card, parent, false);
        return new RecipeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecipeViewHolder holder, int position) {
        Recipe recipe = recipes.get(position);

        int heightPx = Math.round(TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                recipe.getImageHeightDp(),
                context.getResources().getDisplayMetrics()
        ));
        ViewGroup.LayoutParams photoParams = holder.ivRecipePhoto.getLayoutParams();
        if (photoParams.height != heightPx) {
            photoParams.height = heightPx;
            holder.ivRecipePhoto.setLayoutParams(photoParams);
        }

        holder.ivRecipePhoto.setImageResource(recipe.getImageResId());
        holder.ivRecipePhoto.setContentDescription(
                context.getString(R.string.cd_recipe_photo_format, recipe.getTitle())
        );
        holder.tvCardCategory.setText(recipe.getCategory());
        holder.tvCardPrepTime.setText(recipe.getPrepTime());
        holder.tvRecipeTitle.setText(recipe.getTitle());
        holder.tvRecipeAuthor.setText(recipe.getAuthor());

        bindBookmarkState(holder.ibCardBookmark, userPreferences.isBookmarked(recipe.getId()));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onRecipeClick(recipe);
            }
        });

        holder.ibCardBookmark.setOnClickListener(v -> {
            int adapterPos = holder.getBindingAdapterPosition();
            if (listener != null && adapterPos != RecyclerView.NO_POSITION) {
                listener.onBookmarkToggle(recipes.get(adapterPos), adapterPos);
            }
        });
    }

    private void bindBookmarkState(ImageButton button, boolean isSaved) {
        button.setImageResource(isSaved ? R.drawable.ic_bookmark_filled : R.drawable.ic_bookmark_outline);
        int tintColor = ContextCompat.getColor(
                context,
                isSaved ? R.color.colorBookmarkActiveIcon : R.color.colorBookmarkInactiveIcon
        );
        ImageViewCompat.setImageTintList(button, ColorStateList.valueOf(tintColor));
        button.setContentDescription(context.getString(
                isSaved ? R.string.cd_bookmark_remove : R.string.cd_bookmark_save
        ));
    }

    @Override
    public int getItemCount() {
        return recipes.size();
    }

    static class RecipeViewHolder extends RecyclerView.ViewHolder {
        final ImageView ivRecipePhoto;
        final ImageButton ibCardBookmark;
        final TextView tvCardCategory;
        final TextView tvCardPrepTime;
        final TextView tvRecipeTitle;
        final TextView tvRecipeAuthor;

        RecipeViewHolder(@NonNull View itemView) {
            super(itemView);
            ivRecipePhoto = itemView.findViewById(R.id.ivRecipePhoto);
            ibCardBookmark = itemView.findViewById(R.id.ibCardBookmark);
            tvCardCategory = itemView.findViewById(R.id.tvCardCategory);
            tvCardPrepTime = itemView.findViewById(R.id.tvCardPrepTime);
            tvRecipeTitle = itemView.findViewById(R.id.tvRecipeTitle);
            tvRecipeAuthor = itemView.findViewById(R.id.tvRecipeAuthor);
        }
    }
}

