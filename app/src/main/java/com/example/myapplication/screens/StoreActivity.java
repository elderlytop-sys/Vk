package com.example.myapplication.screens;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

// ИСПРАВЛЕНО: убираем rustoremvp, ставим myapplication
import com.example.myapplication.R;
import com.example.myapplication.adapter.AppsAdapter;
import com.example.myapplication.data.MockData;

public class StoreActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private Button btnCategories;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_store);

        // Инициализация view
        recyclerView = findViewById(R.id.recyclerView);
        btnCategories = findViewById(R.id.btnCategories);

        // Настройка RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        AppsAdapter adapter = new AppsAdapter(MockData.getApps(), this);
        recyclerView.setAdapter(adapter);
    }
}