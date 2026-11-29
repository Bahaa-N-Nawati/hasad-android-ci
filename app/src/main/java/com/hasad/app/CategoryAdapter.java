package com.hasad.app;

import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

    private final List<Category> categories;

    public CategoryAdapter(List<Category> categories) {
        this.categories = categories;
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category, parent, false);
        return new CategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        holder.bind(categories.get(position));
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    static class CategoryViewHolder extends RecyclerView.ViewHolder {

        private final ImageView imageCategory;
        private final TextView textName;
        private final TextView textItemsCount;
        private final TextView textInCart;

        CategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            imageCategory = itemView.findViewById(R.id.imageCategory);
            textName = itemView.findViewById(R.id.textName);
            textItemsCount = itemView.findViewById(R.id.textItemsCount);
            textInCart = itemView.findViewById(R.id.textInCart);
        }

        void bind(Category category) {
            imageCategory.setImageResource(category.getImageRes());
            textName.setText(category.getName());

            // "more than 200 items" with the number bigger, as in the design.
            String text = itemView.getContext().getString(R.string.more_than_items, category.getItemsCount());
            String number = String.valueOf(category.getItemsCount());
            int start = text.indexOf(number);
            SpannableString styled = new SpannableString(text);
            styled.setSpan(new AbsoluteSizeSpan(20, true), start, start + number.length(),
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            textItemsCount.setText(styled);

            if (category.getItemsInCart() > 0) {
                textInCart.setVisibility(View.VISIBLE);
                textInCart.setText(itemView.getContext()
                        .getString(R.string.items_in_cart, category.getItemsInCart()));
            } else {
                textInCart.setVisibility(View.GONE);
            }
        }
    }
}
