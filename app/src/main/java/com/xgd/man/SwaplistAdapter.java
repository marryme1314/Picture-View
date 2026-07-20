package com.xgd.man;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

import java.util.ArrayList;
import java.util.List;

public class SwaplistAdapter extends RecyclerView.Adapter<SwaplistAdapter.ViewHolder> {

    private SwaplistActivity activity;
    private Context context;
    private List<SwaplistActivity.WallpaperItem> dataList = new ArrayList<>();

    public SwaplistAdapter(SwaplistActivity activity) {
        this.activity = activity;
        this.context = activity;
    }

    public void setData(List<SwaplistActivity.WallpaperItem> newData) {
        this.dataList = newData;
        notifyDataSetChanged();
    }



    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_wallpaper, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        if (dataList != null && position < dataList.size()) {
            SwaplistActivity.WallpaperItem item = dataList.get(position);
            if (item != null && item.getImageUrl() != null) {

                Glide.with(context)
                        .load(item.getImageUrl())
                        .diskCacheStrategy(DiskCacheStrategy.ALL)
                        .into(holder.imageView);


                holder.imageView.setOnClickListener(v -> {
                    activity.showImagePreview(item.getImageUrl());
                });
            }
        }
    }

    @Override
    public int getItemCount() {
        return dataList == null ? 0 : dataList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageView);
        }
    }
}