package org.example.Model;

public class Zone {
    private int id;
    private String zoneName;
    private String description;
    private double priceMultiplier;
    public Zone(){};
    public Zone(int id, String zoneName, String description, double priceMultiplier) {
        this.id = id;
        this.zoneName = zoneName;
        this.description = description;
        this.priceMultiplier = priceMultiplier;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getZoneName() {
        return zoneName;
    }

    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPriceMultiplier() {
        return priceMultiplier;
    }

    public void setPriceMultiplier(double priceMultiplier) {
        this.priceMultiplier = priceMultiplier;
    }
}
