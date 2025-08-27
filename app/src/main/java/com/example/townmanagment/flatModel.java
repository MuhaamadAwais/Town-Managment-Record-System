package com.example.townmanagment;

public class flatModel {

    private int FlatNo;
    private int FLoorNo;
    private String TownName;
    private String Size;
    private double Demand;
    private String SellerNameFlat;
    private String SellerPhoneFlat;

    public flatModel(int flatNo, int FLoorNo, String townName, String size, double demand, String sellerNameFlat, String sellerPhoneFlat) {
        FlatNo = flatNo;
        this.FLoorNo = FLoorNo;
        TownName = townName;
        Size = size;
        Demand = demand;
        SellerNameFlat = sellerNameFlat;
        SellerPhoneFlat = sellerPhoneFlat;
    }

    public int getFlatNo() {
        return FlatNo;
    }

    public void setFlatNo(int flatNo) {
        FlatNo = flatNo;
    }

    public int getFLoorNo() {
        return FLoorNo;
    }

    public void setFLoorNo(int FLoorNo) {
        this.FLoorNo = FLoorNo;
    }

    public String getTownName() {
        return TownName;
    }

    public void setTownName(String townName) {
        TownName = townName;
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

    public String getSellerNameFlat() {
        return SellerNameFlat;
    }

    public void setSellerNameFlat(String sellerNameFlat) {
        SellerNameFlat = sellerNameFlat;
    }

    public String getSellerPhoneFlat() {
        return SellerPhoneFlat;
    }

    public void setSellerPhoneFlat(String sellerPhoneFlat) {
        SellerPhoneFlat = sellerPhoneFlat;
    }
}
