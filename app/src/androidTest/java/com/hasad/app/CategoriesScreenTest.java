package com.hasad.app;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withEffectiveVisibility;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.espresso.matcher.ViewMatchers.Visibility;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class CategoriesScreenTest {

    @Rule
    public ActivityScenarioRule<CategoriesActivity> rule = new ActivityScenarioRule<>(CategoriesActivity.class);

    @Test
    public void categoriesScreen_showsTitleAndCategories() {
        onView(withText(R.string.categories)).check(matches(isDisplayed()));
        onView(withText("Vegetables")).check(matches(isDisplayed()));
        // The third card may sit at the bottom edge on small screens, so only its visibility is checked.
        onView(withText("Meat")).check(matches(withEffectiveVisibility(Visibility.VISIBLE)));
    }

    @Test
    public void meatCategory_showsOneItemInTheCart() {
        onView(withText("1 item on the cart")).check(matches(withEffectiveVisibility(Visibility.VISIBLE)));
    }
}
