package org.example.Model;

import org.example.ENUM.PcStatus;

public class PC {
    private int id;
    private String pcNumber;
    private Zone zone;
    private String config;
    private double pricePerHour;
    private PcStatus status;
    public PC(){};
    public PC(int id, String pcNumber, Zone zone, String config, double pricePerHour, PcStatus status) {
        this.id = id;
        this.pcNumber = pcNumber;
        this.zone = zone;
        this.config = config;
        this.pricePerHour = pricePerHour;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPcNumber() {
        return pcNumber;
    }

    public void setPcNumber(String pcNumber) {
        this.pcNumber = pcNumber;
    }

    public Zone getZone() {
        return zone;
    }

    public void setZone(Zone zone) {
        this.zone = zone;
    }

    public String getConfig() {
        return config;
    }

    public void setConfig(String config) {
        this.config = config;
    }

    public double getPricePerHour() {
        return pricePerHour;
    }

    public void setPricePerHour(double pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public PcStatus getStatus() {
        return status;
    }

    public void setStatus(PcStatus status) {
        this.status = status;
    }
    @Override
    public String toString() {
        return String.format(
                "ID:%d | PC:%s | Zone:%s | Price:%.0f | Status:%s",
                id,
                pcNumber,
                zone.getZoneName(),
                pricePerHour,
                status
        );
    }
}
