package com.example.townmanagment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class flatAdapter extends RecyclerView.Adapter<flatAdapter.ViewHolder> {

    private List<flatModel> models;
    public flatAdapter(List<flatModel> models){
        this.models=models;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rootView= LayoutInflater.from(parent.getContext()).inflate(R.layout.flatadapter,parent,false);
        return new ViewHolder(rootView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
      flatModel model=models.get(position);
      holder.tv_flatNo.setText(String.valueOf(model.getFlatNo()));
      holder.tv_FloorNo.setText(String.valueOf(model.getFLoorNo()));
      holder.tv_townname.setText(model.getTownName());
      holder.tv_flatSize.setText(model.getSize());
      holder.tv_flatDemand.setText(String.valueOf(model.getDemand()));
      holder.tv_sellerName.setText(model.getSellerNameFlat());
      holder.tv_sellerPhone.setText(model.getSellerPhoneFlat());
    }

    @Override
    public int getItemCount() {
        return models.size();
    }


    public class ViewHolder extends RecyclerView.ViewHolder {
       TextView tv_flatNo,tv_FloorNo,tv_townname,tv_flatSize,tv_flatDemand,tv_sellerName,tv_sellerPhone;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tv_flatNo=itemView.findViewById(R.id.tv_flatNo);
            tv_FloorNo=itemView.findViewById(R.id.tv_FloorNo);
            tv_townname=itemView.findViewById(R.id.tv_townname);
            tv_flatSize=itemView.findViewById(R.id.tv_flatSize);
            tv_flatDemand=itemView.findViewById(R.id.tv_flatDemand);
            tv_sellerName=itemView.findViewById(R.id.tv_sellerName);
            tv_sellerPhone=itemView.findViewById(R.id.tv_sellerPhone);

        }
    }
}
