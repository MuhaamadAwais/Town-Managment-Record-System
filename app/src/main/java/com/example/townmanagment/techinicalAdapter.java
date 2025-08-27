package com.example.townmanagment;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class techinicalAdapter extends RecyclerView.Adapter<techinicalAdapter.VIEWHOLDER> {

    List<techinicalModel> models;

    public techinicalAdapter(List<techinicalModel> models) {
        this.models = models;
    }

    @NonNull
    @Override
    public VIEWHOLDER onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rootView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.securityadapter, parent, false);
        return new VIEWHOLDER(rootView);
    }

    @Override
    public void onBindViewHolder(@NonNull VIEWHOLDER holder, int position) {
        techinicalModel model = models.get(position);

        holder.tv_name.setText(model.getName());
        holder.tv_dutyRole.setText(model.getROLE());
        holder.tv_dutyDepartment.setText(model.getDEPARTMENT());
        holder.tv_dutyShift.setText(model.getSHIFT());
    }

    @Override
    public int getItemCount() {
        return models.size();
    }

    class VIEWHOLDER extends RecyclerView.ViewHolder {
        TextView tv_name, tv_dutyRole, tv_dutyDepartment, tv_dutyShift;

        @SuppressLint("WrongViewCast")
        public VIEWHOLDER(@NonNull View itemView) {
            super(itemView);
            tv_name = itemView.findViewById(R.id.tv_name);
            tv_dutyRole = itemView.findViewById(R.id.tv_dutyRole);
            tv_dutyDepartment = itemView.findViewById(R.id.tv_dutyDepartment);
            tv_dutyShift = itemView.findViewById(R.id.tv_dutyShift);
        }
    }
}
