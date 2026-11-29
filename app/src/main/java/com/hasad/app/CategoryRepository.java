package com.hasad.app;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Supplies the categories shown on the Categories screen. */
public final class CategoryRepository {

    private CategoryRepository() {
    }

    /** Same categories, images and numbers as the XD design. */
    public static List<Category> defaultCategories() {
        return Collections.unmodifiableList(Arrays.asList(
                new Category("Fish Foods", R.drawable.img_fish, 200, 0),
                new Category("Vegetables", R.drawable.img_cherries, 150, 0),
                new Category("Meat", R.drawable.img_apples, 70, 1),
                new Category("Fish Foods", R.drawable.img_fish, 200, 0)));
    }

    /** Total number of items in the cart over all categories. */
    public static int itemsInCart(List<Category> categories) {
        int total = 0;
        for (Category category : categories) {
            total += category.getItemsInCart();
        }
        return total;
    }
}
