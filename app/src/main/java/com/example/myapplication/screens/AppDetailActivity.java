package com.example.myapplication.screens;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.myapplication.R;                          // ИСПРАВЛЕНО
import com.example.myapplication.ScreenshotsAdapter;         // ИСПРАВЛЕНО
import com.example.myapplication.data.App;                   // ИСПРАВЛЕНО
import com.example.myapplication.data.MockData;              // ИСПРАВЛЕНО

public class AppDetailActivity extends AppCompatActivity {

    private ImageView ivIcon, ivBack;
    private TextView tvName, tvDeveloper, tvCategory, tvAgeRating, tvDescription;
    private Button btnInstall;
    private RecyclerView rvScreenshots;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_app_detail);

        initViews();

        int appId = getIntent().getIntExtra("app_id", -1);
        App app = MockData.getAppById(appId);

        if (app != null) {
            displayAppDetails(app);
        }

        ivBack.setOnClickListener(v -> finish());

        btnInstall.setOnClickListener(v -> {
            // TODO: установка приложения
        });
    }

    private void initViews() {
        ivBack = findViewById(R.id.ivBack);
        ivIcon = findViewById(R.id.ivIcon);
        tvName = findViewById(R.id.tvName);
        tvDeveloper = findViewById(R.id.tvDeveloper);
        tvCategory = findViewById(R.id.tvCategory);
        tvAgeRating = findViewById(R.id.tvAgeRating);
        tvDescription = findViewById(R.id.tvDescription);
        btnInstall = findViewById(R.id.btnInstall);
        rvScreenshots = findViewById(R.id.rvScreenshots);
    }

    private void displayAppDetails(App app) {
        Glide.with(this).load(app.getIconResId()).into(ivIcon);
        tvName.setText(app.getName());
        tvDeveloper.setText(app.getDeveloper());
        tvCategory.setText(app.getCategory());
        tvAgeRating.setText(app.getAgeRating());
        tvDescription.setText(app.getDescription());

        rvScreenshots.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );
        ScreenshotsAdapter adapter = new ScreenshotsAdapter(
                app.getScreenshotResIds(),
                this
        );
        rvScreenshots.setAdapter(adapter);
    }
}