package org.example.DAO.Interface;

import org.example.Model.Bookings;

import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.List;

public interface IBooking {
    int insertBooking(Connection conn, Bookings booking);
    Bookings findById(int id);
    List<Bookings> findByPcId(int pcId);
    List<Bookings> findByStatus(String status);
    List<Bookings> findAll();
    void updateBooking(Bookings booking);
    void updateStatus(Connection conn, int id, String status);
    boolean checkAvailable(Connection conn, int pcId, LocalDateTime start, LocalDateTime end);
    List<Bookings> getPendingBookings(Connection conn);
    List<Bookings> findActiveByUser(int userId);
}
