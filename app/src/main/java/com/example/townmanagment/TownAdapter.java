package com.example.townmanagment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class TownAdapter extends RecyclerView.Adapter<TownAdapter.TownViewHolder> {
private List<Town> towns;
    public TownAdapter( List<Town> towns) {
        this.towns = towns;
    }

    @Override
    public TownViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.townadapter, parent, false);
        return new TownViewHolder(view);
    }

    @Override
    public void onBindViewHolder(TownViewHolder holder, int position) {
        Town town = towns.get(position);
        holder.tvName.setText(town.getName());
        holder.tvLocation.setText(town.getLocation());
        holder.tvTotalPlots.setText(String.valueOf(town.getTotalPlots()));
        holder.iv_image.setOnClickListener(v -> {
            Context context = v.getContext();
            Intent intent = new Intent(context, ImageViewActivity.class);
            intent.putExtra("image_path", town.getImagePath());
            context.startActivity(intent);
        });

        if (town.getImagePath() != null && !town.getImagePath().isEmpty()) {
            holder.iv_image.setImageURI(Uri.parse(town.getImagePath()));
        } else {
            holder.iv_image.setImageResource(R.drawable.placeholder_image); // Optional fallback
        }
    }

    @Override
    public int getItemCount() {
        return towns.size();
    }

    class TownViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvLocation, tvTotalPlots;
         ImageView iv_image;
        public TownViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_townName);
            tvLocation = itemView.findViewById(R.id.tv_townLocation);
            tvTotalPlots = itemView.findViewById(R.id.tv_totalplot);
            iv_image=itemView.findViewById(R.id.iv_image);
        }
    }
}
