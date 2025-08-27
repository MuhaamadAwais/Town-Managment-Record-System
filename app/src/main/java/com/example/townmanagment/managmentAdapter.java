package com.example.townmanagment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class managmentAdapter extends RecyclerView.Adapter<managmentAdapter.VIEWHOLDER> {
    List<managmentModel> model;

    public managmentAdapter(List<managmentModel> model) {
        this.model = model;
    }

    @NonNull
    @Override
    public VIEWHOLDER onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rootView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.managmentadapter, parent, false);
        return new VIEWHOLDER(rootView);
    }

    @Override
    public void onBindViewHolder(@NonNull VIEWHOLDER holder, int position) {
        managmentModel models = model.get(position);
        holder.tv_name.setText(models.getName());
        holder.tv_dutysalary.setText(models.getSalary());
        holder.tv_dutyRole.setText(models.getROLE());
        holder.tv_dutyDepartment.setText(models.getDEPARTMENT());
        holder.tv_dutyShift.setText(models.getSHIFT());
    }

    @Override
    public int getItemCount() {
        return model.size();
    }

    class VIEWHOLDER extends RecyclerView.ViewHolder {
        TextView tv_name,tv_dutysalary, tv_dutyRole, tv_dutyDepartment, tv_dutyShift;
        public VIEWHOLDER(@NonNull View itemView) {
            super(itemView);
            tv_name = itemView.findViewById(R.id.tv_name);
            tv_dutysalary=itemView.findViewById(R.id.tv_dutySalary);
            tv_dutyRole = itemView.findViewById(R.id.tv_dutyRole);
            tv_dutyDepartment = itemView.findViewById(R.id.tv_dutyDepartment);
            tv_dutyShift = itemView.findViewById(R.id.tv_dutyShift);


        }
    }
}
