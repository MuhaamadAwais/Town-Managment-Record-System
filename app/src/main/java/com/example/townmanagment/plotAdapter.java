package com.example.townmanagment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class plotAdapter extends RecyclerView.Adapter<plotAdapter.ViewHolder> {
   List<plotModel> plots;
   public plotAdapter(List<plotModel> plots){
       this.plots=plots;

    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
       View rootView=LayoutInflater.from(parent.getContext()).inflate(R.layout.plotadapter,parent,false);
       return new ViewHolder(rootView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
       plotModel plot=plots.get(position);
       holder.tv_plotNo.setText(String.valueOf(plot.getPlotNo()));
       holder.tv_townplotName.setText(plot.getTownNamePlot());
       holder.tv_plotSize.setText(plot.getSize());
       holder.tv_plotDemand.setText(String.valueOf(plot.getDemand()));
       holder.tv_sellerName.setText(plot.getSellerName());
       holder.tv_sellerPhone.setText(plot.getPhoneNo());

    }

    @Override
    public int getItemCount() {
        return plots.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView tv_plotNo,tv_townplotName,tv_plotSize,tv_plotDemand,tv_sellerName,tv_sellerPhone;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tv_plotNo=itemView.findViewById(R.id.tv_plotNo);
            tv_townplotName=itemView.findViewById(R.id.tv_townplotName);
            tv_plotSize=itemView.findViewById(R.id.tv_plotSize);
            tv_plotDemand=itemView.findViewById(R.id.tv_plotDemand);
            tv_sellerName=itemView.findViewById(R.id.tv_sellerName);
            tv_sellerPhone=itemView.findViewById(R.id.tv_sellerPhone);

        }
    }
}
