package com.hasad.app;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class SignUpFlowTest {

    @Rule
    public ActivityScenarioRule<SignUpActivity> rule = new ActivityScenarioRule<>(SignUpActivity.class);

    @Test
    public void signUpScreen_showsTheForm() {
        onView(withText(R.string.welcome_back)).check(matches(isDisplayed()));
        onView(withId(R.id.buttonSignUp)).check(matches(isDisplayed()));
    }

    @Test
    public void pressingSignUp_opensFinishScreen() {
        onView(withId(R.id.buttonSignUp)).perform(click());

        onView(withText(R.string.finish)).check(matches(isDisplayed()));
        onView(withId(R.id.buttonGetStart)).check(matches(isDisplayed()));
    }
}
