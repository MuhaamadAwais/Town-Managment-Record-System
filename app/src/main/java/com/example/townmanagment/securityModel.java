package com.example.townmanagment;

public class securityModel {
    String name,fatherName,permanentAddress,currentAddress,area,time,shift;
    long cnic,contact;

    public securityModel(String name, String fatherName, String permanentAddress, String currentAddress, String area, String time, String shift, long cnic, long contact) {
        this.name = name;
        this.fatherName = fatherName;
        this.permanentAddress = permanentAddress;
        this.currentAddress = currentAddress;
        this.area = area;
        this.time = time;
        this.shift = shift;
        this.cnic = cnic;
        this.contact = contact;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getPermanentAddress() {
        return permanentAddress;
    }

    public void setPermanentAddress(String permanentAddress) {
        this.permanentAddress = permanentAddress;
    }

    public String getCurrentAddress() {
        return currentAddress;
    }

    public void setCurrentAddress(String currentAddress) {
        this.currentAddress = currentAddress;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    public long getCnic() {
        return cnic;
    }

    public void setCnic(long cnic) {
        this.cnic = cnic;
    }

    public long getContact() {
        return contact;
    }

    public void setContact(long contact) {
        this.contact = contact;
    }
}
