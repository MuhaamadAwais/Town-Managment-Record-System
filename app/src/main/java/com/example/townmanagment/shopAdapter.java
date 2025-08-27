package com.example.townmanagment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class shopAdapter extends RecyclerView.Adapter<shopAdapter.ViewHolder>{
    private List<shopModel> models;
    public shopAdapter(List<shopModel> models){
        this.models=models;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rootView= LayoutInflater.from(parent.getContext()).inflate(R.layout.shopadapter,parent,false);
        return new ViewHolder(rootView);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        shopModel model = models.get(position);
        holder.tv_shopNo.setText(String.valueOf(model.getShopNo()));
        holder.tv_townshopName.setText(model.getTownNamePlot());
        holder.tv_shopSize.setText(model.getShopSize());
        holder.tv_shopDemand.setText(String.valueOf(model.getShopDemand()));
        holder.tv_sellerName.setText(model.getSellerName());
        holder.tv_sellerPhone.setText(model.getShopSellerPhoneNo());
    }


    @Override
    public int getItemCount() {
        return models.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView tv_shopNo,tv_townshopName,tv_shopSize,tv_shopDemand,tv_sellerName,tv_sellerPhone;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tv_shopNo=itemView.findViewById(R.id.tv_shopNo);
            tv_townshopName=itemView.findViewById(R.id.tv_townshopName);
            tv_shopSize=itemView.findViewById(R.id.tv_shopSize);
            tv_shopDemand=itemView.findViewById(R.id.tv_shopDemand);
            tv_sellerName=itemView.findViewById(R.id.tv_sellerName);
            tv_sellerPhone=itemView.findViewById(R.id.tv_sellerPhone);
        }
    }
}
