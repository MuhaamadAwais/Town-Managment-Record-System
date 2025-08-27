package com.example.townmanagment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class securityAdapter extends RecyclerView.Adapter<securityAdapter.ViewHolder>{
    List<securityModel> model;

    public securityAdapter(List<securityModel> model) {
        this.model = model;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rootView= LayoutInflater.from(parent.getContext()).inflate(R.layout.securityadapter,parent,false);
        return new ViewHolder(rootView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
       securityModel models=model.get(position);
        holder.tv_name.setText(models.getName());
        holder.tv_dutyArea.setText(models.getArea());
        holder.tv_dutyHour.setText(models.getTime());
        holder.tv_dutyShift.setText(models.getShift());
    }

    @Override
    public int getItemCount() {
        return model.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView tv_name,tv_dutyArea,tv_dutyShift,tv_dutyHour;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tv_name=itemView.findViewById(R.id.tv_name);
            tv_dutyArea=itemView.findViewById(R.id.tv_dutyArea);
            tv_dutyShift=itemView.findViewById(R.id.tv_dutyShift);
            tv_dutyHour=itemView.findViewById(R.id.tv_dutyHour);
        }
    }
}
