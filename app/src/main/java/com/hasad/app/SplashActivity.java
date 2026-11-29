package com.hasad.app;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

/** First screen: shows the logo for a moment, then opens the sign-up screen. */
public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_DELAY_MS = 3000;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable openSignUp = () -> {
        startActivity(new Intent(this, SignUpActivity.class));
        finish();
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        handler.postDelayed(openSignUp, SPLASH_DELAY_MS);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(openSignUp);
        super.onDestroy();
    }
}
