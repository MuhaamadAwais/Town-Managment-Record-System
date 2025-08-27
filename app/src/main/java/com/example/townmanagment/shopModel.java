package com.example.townmanagment;

public class shopModel {
    private  int ShopNo;
    private  String TownNamePlot;
    private  String ShopSize;
    private  double ShopDemand;
    private  String SellerName,ShopSellerPhoneNo;

    public shopModel(int shopNo, String townNamePlot, String shopSize, double shopDemand, String sellerName, String shopSellerPhoneNo) {
        ShopNo = shopNo;
        TownNamePlot = townNamePlot;
        ShopSize = shopSize;
        ShopDemand = shopDemand;
        SellerName = sellerName;
        ShopSellerPhoneNo = shopSellerPhoneNo;
    }

    public int getShopNo() {
        return ShopNo;
    }

    public void setShopNo(int shopNo) {
        ShopNo = shopNo;
    }

    public String getTownNamePlot() {
        return TownNamePlot;
    }

    public void setTownNamePlot(String townNamePlot) {
        TownNamePlot = townNamePlot;
    }

    public String getShopSize() {
        return ShopSize;
    }

    public void setShopSize(String shopSize) {
        ShopSize = shopSize;
    }

    public double getShopDemand() {
        return ShopDemand;
    }

    public void setShopDemand(double shopDemand) {
        ShopDemand = shopDemand;
    }

    public String getSellerName() {
        return SellerName;
    }

    public void setSellerName(String sellerName) {
        SellerName = sellerName;
    }

    public String getShopSellerPhoneNo() {
        return ShopSellerPhoneNo;
    }

    public void setShopSellerPhoneNo(String shopSellerPhoneNo) {
        ShopSellerPhoneNo = shopSellerPhoneNo;
    }
}
