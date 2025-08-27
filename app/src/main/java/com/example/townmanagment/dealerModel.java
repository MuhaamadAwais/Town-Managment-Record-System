package com.example.townmanagment;

public class dealerModel {
    private int id;
    private String name;
    private String cnic;
    private String phone;
    private String address;
    private String assignedTown;
    private String addedDate;

    public dealerModel(int id, String name, String cnic, String phone, String address, String assignedTown, String addedDate) {
        this.id = id;
        this.name = name;
        this.cnic = cnic;
        this.phone = phone;
        this.address = address;
        this.assignedTown = assignedTown;
        this.addedDate = addedDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCnic() {
        return cnic;
    }

    public void setCnic(String cnic) {
        this.cnic = cnic;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAssignedTown() {
        return assignedTown;
    }

    public void setAssignedTown(String assignedTown) {
        this.assignedTown = assignedTown;
    }

    public String getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(String addedDate) {
        this.addedDate = addedDate;
    }
}
