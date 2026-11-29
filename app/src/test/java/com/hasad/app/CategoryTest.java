package com.hasad.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class CategoryTest {

    @Test
    public void constructor_keepsAllValues() {
        Category category = new Category("Meat", 42, 70, 1);

        assertEquals("Meat", category.getName());
        assertEquals(42, category.getImageRes());
        assertEquals(70, category.getItemsCount());
        assertEquals(1, category.getItemsInCart());
    }

    @Test
    public void hasItemsInCart_isTrueWhenSomethingIsInTheCart() {
        assertTrue(new Category("Meat", 0, 70, 1).hasItemsInCart());
    }

    @Test
    public void hasItemsInCart_isFalseWhenCartIsEmpty() {
        assertFalse(new Category("Vegetables", 0, 150, 0).hasItemsInCart());
    }
}
