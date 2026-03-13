package com.example.athlomart;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.OvershootInterpolator;
import android.widget.Button;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    View logoContainer;
    View appName, tagline;
    Button startBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        logoContainer = findViewById(R.id.logoContainer);
        appName = findViewById(R.id.appName);
        tagline = findViewById(R.id.tagline);
        startBtn = findViewById(R.id.startBtn);

        // Initial states for animation
        logoContainer.setScaleX(0f);
        logoContainer.setScaleY(0f);
        logoContainer.setAlpha(0f);
        
        appName.setTranslationY(50f);
        appName.setAlpha(0f);
        
        tagline.setTranslationY(30f);
        tagline.setAlpha(0f);
        
        startBtn.setTranslationY(100f);
        startBtn.setAlpha(0f);

        // Professional Zoom-in animation for Logo
        logoContainer.animate()
                .scaleX(1f)
                .scaleY(1f)
                .alpha(1f)
                .setDuration(1200)
                .setInterpolator(new OvershootInterpolator(1.5f))
                .start();

        // Fade up animation for App Name
        appName.animate()
                .translationY(0f)
                .alpha(1f)
                .setDuration(800)
                .setStartDelay(500)
                .start();

        // Fade up animation for Tagline
        tagline.animate()
                .translationY(0f)
                .alpha(1f)
                .setDuration(800)
                .setStartDelay(800)
                .start();

        // Reveal Get Started button
        startBtn.animate()
                .translationY(0f)
                .alpha(1f)
                .setDuration(1000)
                .setStartDelay(1200)
                .start();

        startBtn.setOnClickListener(v -> {
            Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
