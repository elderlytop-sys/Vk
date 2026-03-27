package com.example.myapplication.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.myapplication.R;
import com.example.myapplication.data.App;
import com.example.myapplication.screens.AppDetailActivity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AppsAdapter extends RecyclerView.Adapter<AppsAdapter.ViewHolder> {

    private List<App> apps;
    private Context context;
    private Map<String, Integer> categoryIcons;

    public AppsAdapter(List<App> apps, Context context) {
        this.apps = apps;
        this.context = context;
        initCategoryIcons();
    }

    private void initCategoryIcons() {
        categoryIcons = new HashMap<>();

        // Используем доступные иконки
        categoryIcons.put("Финансы", R.drawable.ic_category_finance);
        categoryIcons.put("Транспорт", R.drawable.ic_launcher_foreground);
        categoryIcons.put("Игры", R.drawable.ic_launcher_foreground);
        categoryIcons.put("Государственные", R.drawable.ic_gosuslugi);
        categoryIcons.put("Социальные", R.drawable.ic_vk);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_app, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        App app = apps.get(position);

        holder.tvName.setText(app.getName());
        holder.tvDescription.setText(app.getDescription());
        holder.tvCategory.setText(app.getCategory());

        // Загрузка иконки приложения
        Glide.with(context)
                .load(app.getIconResId())
                .placeholder(R.drawable.ic_launcher_foreground)
                .error(R.drawable.ic_launcher_foreground)
                .into(holder.ivIcon);

        // Загрузка иконки категории
        Integer categoryIconRes = categoryIcons.get(app.getCategory());
        if (categoryIconRes != null) {
            holder.ivCategoryIcon.setImageResource(categoryIconRes);
            holder.ivCategoryIcon.setVisibility(View.VISIBLE);
        } else {
            holder.ivCategoryIcon.setVisibility(View.GONE);
        }

        holder.cardView.setOnClickListener(v -> {
            Intent intent = new Intent(context, AppDetailActivity.class);
            intent.putExtra("app_id", app.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return apps.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        ImageView ivIcon;
        ImageView ivCategoryIcon;  // ЭТО ПОЛЕ ТЕПЕРЬ ЕСТЬ В XML
        TextView tvName, tvDescription, tvCategory;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            ivIcon = itemView.findViewById(R.id.ivIcon);
            ivCategoryIcon = itemView.findViewById(R.id.ivCategoryIcon);  // ИЩЕТ ЭТОТ ID
            tvName = itemView.findViewById(R.id.tvName);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvCategory = itemView.findViewById(R.id.tvCategory);

            // Добавим проверку на всякий случай
            if (ivCategoryIcon == null) {
                android.util.Log.e("AppsAdapter", "ivCategoryIcon is null! Check item_app.xml");
            }
        }
    }
}