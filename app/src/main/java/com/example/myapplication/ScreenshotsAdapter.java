package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.myapplication.R;

import java.util.List;

public class ScreenshotsAdapter extends RecyclerView.Adapter<ScreenshotsAdapter.ViewHolder> {

    private List<Integer> screenshots;
    private Context context;

    public ScreenshotsAdapter(List<Integer> screenshots, Context context) {
        this.screenshots = screenshots;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_screenshot, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Glide.with(context)
                .load(screenshots.get(position))
                .into(holder.ivScreenshot);
    }

    @Override
    public int getItemCount() {
        return screenshots.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivScreenshot;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivScreenshot = itemView.findViewById(R.id.ivScreenshot);
        }
    }
}