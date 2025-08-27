package com.example.townmanagment;

public class homeModel {

    private  int HomeNo;
    private  String TownNamePlot;
    private String Portion;
    private  String Size;
    private  double Demand;
    private  String SellerName,PhoneNo;

    public homeModel(int homeNo, String townNamePlot, String portion, String size, double demand, String sellerName, String phoneNo) {
        HomeNo = homeNo;
        TownNamePlot = townNamePlot;
        Portion = portion;
        Size = size;
        Demand = demand;
        SellerName = sellerName;
        PhoneNo = phoneNo;
    }

    public int getHomeNo() {
        return HomeNo;
    }

    public void setHomeNo(int homeNo) {
        HomeNo = homeNo;
    }

    public String getTownNamePlot() {
        return TownNamePlot;
    }

    public void setTownNamePlot(String townNamePlot) {
        TownNamePlot = townNamePlot;
    }

    public String getPortion(){
        return Portion;
    }

    public void setportion(String portion) {
        portion= portion;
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
