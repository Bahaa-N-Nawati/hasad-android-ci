package com.hasad.app;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class CategoriesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categories);

        // Same categories, images and numbers as the XD design.
        List<Category> categories = Arrays.asList(
                new Category("Fish Foods", R.drawable.img_fish, 200, 0),
                new Category("Vegetables", R.drawable.img_cherries, 150, 0),
                new Category("Meat", R.drawable.img_apples, 70, 1),
                new Category("Fish Foods", R.drawable.img_fish, 200, 0));

        RecyclerView recyclerView = findViewById(R.id.recyclerCategories);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new CategoryAdapter(categories));
    }
}
