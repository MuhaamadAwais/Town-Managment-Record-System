package com.example.townmanagment;

public class supporter {
    private String Name,Salary,ADDRESS,SUPERVISOR,SHIFT;
    private long CNICNUMBER,CONTACTNUMBER,AsginNumber;

    public supporter(String name, String salary,  String ADDRESS, String SUPERVISOR, String SHIFT, long CNICNUMBER, long CONTACTNUMBER,long AsginNumber) {
        Name = name;
        Salary = salary;
        this.ADDRESS = ADDRESS;
        this.SUPERVISOR = SUPERVISOR;
        this.SHIFT = SHIFT;
        this.CNICNUMBER = CNICNUMBER;
        this.CONTACTNUMBER = CONTACTNUMBER;
        this.AsginNumber=AsginNumber;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getSalary() {
        return Salary;
    }

    public void setSalary(String salary) {
        Salary = salary;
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

    public long getAsginNumber() {
        return AsginNumber;
    }

    public void setAsginNumber(long asginNumber) {
        AsginNumber = asginNumber;
    }
}
