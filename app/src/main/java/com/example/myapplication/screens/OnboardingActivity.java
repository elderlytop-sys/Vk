package com.example.myapplication.screens;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;  // ИСПРАВЛЕНО

public class OnboardingActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "myapp_prefs";
    private static final String KEY_FIRST_LAUNCH = "first_launch";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        ImageView ivLogo = findViewById(R.id.ivLogo);
        TextView tvWelcome = findViewById(R.id.tvWelcome);
        Button btnStart = findViewById(R.id.btnStart);

        tvWelcome.setText("Добро пожаловать в RuStore!\nМагазин российских приложений");

        btnStart.setOnClickListener(v -> {
            // Сохраняем, что онбординг показан
            SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            prefs.edit().putBoolean(KEY_FIRST_LAUNCH, false).apply();

            // Переходим на витрину
            startActivity(new Intent(OnboardingActivity.this, StoreActivity.class));
            finish();
        });
    }

    // Проверка, первый ли запуск
    public static boolean isFirstLaunch(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean(KEY_FIRST_LAUNCH, true);
    }
}