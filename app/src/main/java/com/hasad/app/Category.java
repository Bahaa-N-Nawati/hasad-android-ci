package com.hasad.app;

import androidx.annotation.DrawableRes;

/** One category card on the Categories screen. */
public class Category {

    private final String name;
    @DrawableRes
    private final int imageRes;
    private final int itemsCount;
    private final int itemsInCart;

    public Category(String name, @DrawableRes int imageRes, int itemsCount, int itemsInCart) {
        this.name = name;
        this.imageRes = imageRes;
        this.itemsCount = itemsCount;
        this.itemsInCart = itemsInCart;
    }

    public String getName() {
        return name;
    }

    public int getImageRes() {
        return imageRes;
    }

    public int getItemsCount() {
        return itemsCount;
    }

    public int getItemsInCart() {
        return itemsInCart;
    }

    /** True when the user already added items of this category to the cart. */
    public boolean hasItemsInCart() {
        return itemsInCart > 0;
    }
}
