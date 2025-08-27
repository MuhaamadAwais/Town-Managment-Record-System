package com.example.townmanagment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class homeAdapter extends RecyclerView.Adapter<homeAdapter.ViewHolder>{
    List<homeModel> models;
    public homeAdapter(List<homeModel> models){
        this.models=models;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rootView=LayoutInflater.from(parent.getContext()).inflate(R.layout.homeadapter,parent,false);
        return new ViewHolder(rootView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
    homeModel model=models.get(position);
    holder.tv_homeNo.setText(String.valueOf(model.getHomeNo()));
    holder.tv_townhomeName.setText(model.getTownNamePlot());
    holder.tv_homePurshion.setText(model.getPortion());
    holder.tv_homeSize.setText(model.getSize());
    holder.tv_homeDemand.setText(String.valueOf(model.getDemand()));
    holder.tv_homesellerName.setText(model.getSellerName());
    holder.tv_homesellerPhone.setText(model.getPhoneNo());
    }

    @Override
    public int getItemCount() {
        return models.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView tv_homeNo,tv_townhomeName,tv_homePurshion,tv_homeSize,tv_homeDemand,tv_homesellerName,tv_homesellerPhone;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tv_homeNo=itemView.findViewById(R.id.tv_homeNo);
            tv_townhomeName=itemView.findViewById(R.id.tv_townhomeName);
            tv_homePurshion=itemView.findViewById(R.id.tv_homePurshion);
            tv_homeSize=itemView.findViewById(R.id.tv_homeSize);
            tv_homeDemand=itemView.findViewById(R.id.tv_homeDemand);
            tv_homesellerName=itemView.findViewById(R.id.tv_homesellerName);
            tv_homesellerPhone=itemView.findViewById(R.id.tv_homesellerPhone);
        }
    }
}
