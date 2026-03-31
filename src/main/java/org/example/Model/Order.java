package org.example.Model;

public class Order {
    private int id;
    private int bookingId;
    private String status;
    public Order(){};
    public Order(int id, int bookingId, String status) {
        this.id = id;
        this.bookingId = bookingId;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
