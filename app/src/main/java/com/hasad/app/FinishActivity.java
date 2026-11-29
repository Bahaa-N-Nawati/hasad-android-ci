package com.hasad.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class FinishActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_finish);

        Button buttonGetStart = findViewById(R.id.buttonGetStart);
        buttonGetStart.setOnClickListener(v -> {
            Intent intent = new Intent(this, CategoriesActivity.class);
            // Start a fresh task so "back" does not return to the sign-up flow.
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}
