package com.example.townmanagment;
public class Town {
    private int id;
    private String name;
    private String location;
    private String imagePath;
    private int totalPlots;

    public Town(int id, String name, String location, String imagePath, int totalPlots) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.imagePath = imagePath;
        this.totalPlots = totalPlots;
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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public int getTotalPlots() {
        return totalPlots;
    }

    public void setTotalPlots(int totalPlots) {
        this.totalPlots = totalPlots;
    }

    // Add getters and setters here if needed
}
