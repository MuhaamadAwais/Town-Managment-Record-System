package com.example.townmanagment;

public class plotModel {

   private  int PlotNo;
   private  String TownNamePlot;
   private  String Size;
   private  double Demand;
   private  String SellerName,PhoneNo;

    public plotModel(int plotNo, String townNamePlot, String size, double demand, String sellerName, String phoneNo) {
        PlotNo = plotNo;
        TownNamePlot = townNamePlot;
        Size = size;
        Demand = demand;
        SellerName = sellerName;
        PhoneNo = phoneNo;
    }

    public int getPlotNo() {
        return PlotNo;
    }

    public void setPlotNo(int plotNo) {
        PlotNo = plotNo;
    }

    public String getTownNamePlot() {
        return TownNamePlot;
    }

    public void setTownNamePlot(String townNamePlot) {
        TownNamePlot = townNamePlot;
    }

    public String getSize() {
        return Size;
    }

    public void setSize(String size) {
        Size = size;
    }

    public double getDemand() {
        return Demand;
    }

    public void setDemand(double demand) {
        Demand = demand;
    }

    public String getSellerName() {
        return SellerName;
    }

    public void setSellerName(String sellerName) {
        SellerName = sellerName;
    }

    public String getPhoneNo() {
        return PhoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        PhoneNo = phoneNo;
    }
}
