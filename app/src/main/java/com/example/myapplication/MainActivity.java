package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;  // ИСПРАВЛЕНО: support → androidx

import com.example.myapplication.screens.OnboardingActivity;  // ИСПРАВЛЕНО
import com.example.myapplication.screens.StoreActivity;       // ИСПРАВЛЕНО

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Не нужен setContentView, так сразу редиректим

        // Проверяем, первый ли запуск
        if (OnboardingActivity.isFirstLaunch(this)) {
            startActivity(new Intent(this, OnboardingActivity.class));
        } else {
            startActivity(new Intent(this, StoreActivity.class));
        }

        finish(); // Закрываем MainActivity
    }
}