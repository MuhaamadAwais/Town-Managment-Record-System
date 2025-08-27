package com.example.townmanagment;

public class techinicalModel {
    private String Name,EMAILADDRESS,ADDRESS,SUPERVISOR,ROLE,DEPARTMENT,SHIFT;
    private long CNICNUMBER,CONTACTNUMBER;


    public techinicalModel(String name, String EMAILADDRESS, String ADDRESS, String SUPERVISOR, String ROLE, String DEPARTMENT, String SHIFT, long CNICNUMBER, long CONTACTNUMBER) {
        Name = name;
        this.EMAILADDRESS = EMAILADDRESS;
        this.ADDRESS = ADDRESS;
        this.SUPERVISOR = SUPERVISOR;
        this.ROLE = ROLE;
        this.DEPARTMENT = DEPARTMENT;
        this.SHIFT = SHIFT;
        this.CNICNUMBER = CNICNUMBER;
        this.CONTACTNUMBER = CONTACTNUMBER;
    }



    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getEMAILADDRESS() {
        return EMAILADDRESS;
    }

    public void setEMAILADDRESS(String EMAILADDRESS) {
        this.EMAILADDRESS = EMAILADDRESS;
    }

    public String getADDRESS() {
        return ADDRESS;
    }

    public void setADDRESS(String ADDRESS) {
        this.ADDRESS = ADDRESS;
    }

    public String getSUPERVISOR() {
        return SUPERVISOR;
    }

    public void setSUPERVISOR(String SUPERVISOR) {
        this.SUPERVISOR = SUPERVISOR;
    }

    public String getROLE() {
        return ROLE;
    }

    public void setROLE(String ROLE) {
        this.ROLE = ROLE;
    }

    public String getDEPARTMENT() {
        return DEPARTMENT;
    }

    public void setDEPARTMENT(String DEPARTMENT) {
        this.DEPARTMENT = DEPARTMENT;
    }

    public String getSHIFT() {
        return SHIFT;
    }

    public void setSHIFT(String SHIFT) {
        this.SHIFT = SHIFT;
    }

    public long getCNICNUMBER() {
        return CNICNUMBER;
    }

    public void setCNICNUMBER(long CNICNUMBER) {
        this.CNICNUMBER = CNICNUMBER;
    }

    public long getCONTACTNUMBER() {
        return CONTACTNUMBER;
    }

    public void setCONTACTNUMBER(long CONTACTNUMBER) {
        this.CONTACTNUMBER = CONTACTNUMBER;
    }
}
