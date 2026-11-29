package com.hasad.app;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.Test;

public class CategoryRepositoryTest {

    @Test
    public void defaultCategories_matchTheDesign() {
        List<Category> categories = CategoryRepository.defaultCategories();

        assertEquals(4, categories.size());
        assertEquals("Fish Foods", categories.get(0).getName());
        assertEquals("Vegetables", categories.get(1).getName());
        assertEquals("Meat", categories.get(2).getName());
        assertEquals(150, categories.get(1).getItemsCount());
    }

    @Test
    public void itemsInCart_countsOnlyTheMeatItem() {
        assertEquals(1, CategoryRepository.itemsInCart(CategoryRepository.defaultCategories()));
    }

    @Test
    public void itemsInCart_addsAllCategories() {
        List<Category> categories = Arrays.asList(
                new Category("Fish Foods", 0, 200, 2),
                new Category("Meat", 0, 70, 3));

        assertEquals(5, CategoryRepository.itemsInCart(categories));
    }

    @Test
    public void itemsInCart_isZeroForAnEmptyList() {
        assertEquals(0, CategoryRepository.itemsInCart(Collections.emptyList()));
    }

    @Test(expected = UnsupportedOperationException.class)
    public void defaultCategories_cannotBeChanged() {
        CategoryRepository.defaultCategories().clear();
    }
}
