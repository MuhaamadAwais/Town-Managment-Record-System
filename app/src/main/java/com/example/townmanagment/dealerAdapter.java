package com.example.townmanagment;

import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.lang.Record;
import java.util.List;

public class dealerAdapter extends RecyclerView.Adapter<dealerAdapter.viewHolder>{
    List<dealerModel> models;
    public dealerAdapter(List<dealerModel> models){
        this.models=models;
    }
    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rootView= LayoutInflater.from(parent.getContext()).inflate(R.layout.dealeradapter,parent,false);
        return new viewHolder(rootView);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
     dealerModel model=models.get(position);
     holder.tv_dealerName.setText(model.getName());
     holder.tv_cnic.setText(model.getCnic());
     holder.tv_phoneNumber.setText(model.getPhone());
     holder.tv_address.setText(model.getAddress());
     holder.tv_assignedTown.setText(model.getAssignedTown());
     holder.tv_assignedDate.setText(model.getAddedDate());

    }

    @Override
    public int getItemCount() {
        return models.size();
    }

    public class viewHolder extends RecyclerView.ViewHolder {
        TextView tv_dealerName,tv_cnic,tv_phoneNumber,tv_address,tv_assignedTown,tv_assignedDate;
        public viewHolder(@NonNull View itemView) {
            super(itemView);
            tv_dealerName=itemView.findViewById(R.id.tv_dealerName);
            tv_cnic=itemView.findViewById(R.id.tv_cnic);
            tv_phoneNumber=itemView.findViewById(R.id.tv_phoneNumber);
            tv_address=itemView.findViewById(R.id.tv_address);
            tv_assignedTown=itemView.findViewById(R.id.tv_assignedTown);
            tv_assignedDate=itemView.findViewById(R.id.tv_assignedDate);
        }
    }
}
