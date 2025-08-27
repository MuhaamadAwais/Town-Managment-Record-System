package com.example.townmanagment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class supporterAdapter extends RecyclerView.Adapter<supporterAdapter.VIEWHOLDER>{
    List<supporter> list;

    public supporterAdapter(List<supporter> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public VIEWHOLDER onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
       View rootView= LayoutInflater.from(parent.getContext()).inflate(R.layout.supporteradapter,parent,false);
        return new VIEWHOLDER(rootView);
    }

    @Override
    public void onBindViewHolder(@NonNull VIEWHOLDER holder, int position) {
    supporter models=list.get(position);
    holder.tv_name.setText(models.getName());
    holder.tv_dutySalary.setText(models.getSalary());
    holder.tv_AsignNumber.setText(String.valueOf(models.getAsginNumber()));
    holder.tv_dutyShift.setText(models.getSHIFT());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class VIEWHOLDER extends RecyclerView.ViewHolder {
        TextView tv_name,tv_dutySalary,tv_AsignNumber,tv_dutyShift;
        public VIEWHOLDER(@NonNull View itemView) {
            super(itemView);
            tv_name=itemView.findViewById(R.id.tv_name);
            tv_dutySalary=itemView.findViewById(R.id.tv_dutySalary);
            tv_AsignNumber=itemView.findViewById(R.id.tv_AsignNumber);
            tv_dutyShift=itemView.findViewById(R.id.tv_dutyShift);
        }
    }
}
