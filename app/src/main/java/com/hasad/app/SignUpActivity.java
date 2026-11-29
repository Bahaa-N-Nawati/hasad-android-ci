package com.hasad.app;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class SignUpActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        // "New user? SignIn" with "SignIn" in the brand colour.
        String newUser = getString(R.string.new_user);
        String signIn = getString(R.string.sign_in);
        SpannableString text = new SpannableString(newUser + signIn);
        text.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.primary)),
                newUser.length(), text.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        TextView textSignIn = findViewById(R.id.textSignIn);
        textSignIn.setText(text);

        Button buttonSignUp = findViewById(R.id.buttonSignUp);
        buttonSignUp.setOnClickListener(v -> startActivity(new Intent(this, FinishActivity.class)));
    }
}
