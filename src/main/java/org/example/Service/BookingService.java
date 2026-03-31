package org.example.Service;

import org.example.DAO.Interface.IBooking;
import org.example.DAO.Interface.IPC;
import org.example.DAO.Interface.IUser;
import org.example.DAO.iplm.BookingDAO;
import org.example.DAO.iplm.PCDAO;
import org.example.DAO.iplm.UserDAO;
import org.example.ENUM.BookingStatus;
import org.example.ENUM.PcStatus;
import org.example.ENUM.TransactionType;
import org.example.Model.Bookings;
import org.example.Model.PC;
import org.example.config.DBContext;
import org.example.util.InputUtil;

import java.sql.Connection;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class BookingService {

    private final IPC pcDAO = new PCDAO();
    private final IBooking bookingDAO = new BookingDAO();
    private final IUser userDAO = new UserDAO();
    private final TransactionService transactionService = new TransactionService();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
    public void bookPC(int userId) {

        int zoneId = InputUtil.getInt("Enter zone: ");

        LocalDateTime start;
        LocalDateTime end;
        while (true) {
            start = InputUtil.getDateTime("Start time (yyyy-MM-dd HH:mm): ");

            if (start.isBefore(LocalDateTime.now())) {
                System.out.println("Start time must be >= current time!");
                continue;
            }
            break;
        }
        while (true) {
            end = InputUtil.getDateTime("End time (yyyy-MM-dd HH:mm): ");

            if (!end.isAfter(start)) {
                System.out.println("End time must be after start time!");
                continue;
            }
            break;
        }
        List<PC> pcs = pcDAO.findAvailableByZone(zoneId, start, end);

        if (pcs.isEmpty()) {
            System.out.println("No PC available!");
            return;
        }

        pcs.forEach(System.out::println);
        int pcId = InputUtil.getInt("Choose PC: ");

        PC pc = pcs.stream()
                .filter(p -> p.getId() == pcId)
                .findFirst()
                .orElse(null);

        if (pc == null) {
            System.out.println("Invalid PC selection!");
            return;
        }
        long minutes = Duration.between(start, end).toMinutes();
        double total = (minutes / 60.0) * pc.getPricePerHour();

        System.out.println("===== BOOKING PREVIEW =====");
        System.out.println("PC: " + pc.getPcNumber());
        System.out.println("Zone: " + pc.getZone().getZoneName());
        System.out.println("Start: " + start.format(formatter));
        System.out.println("End: " + end.format(formatter));
        System.out.println("Time: " + minutes + " Minutes");
        System.out.println("Price/hour: " + pc.getPricePerHour());
        System.out.println("Total: " + total + " VND");
        String confirm = InputUtil.getString("Confirm booking? (y/n): ");
        if (!confirm.equalsIgnoreCase("y")) {
            System.out.println("Booking cancelled!");
            return;
        }
        List<PC> recheck =
                pcDAO.findAvailableByZone(zoneId, start, end);

        boolean stillAvailable =
                recheck.stream().anyMatch(p -> p.getId() == pcId);

        if (!stillAvailable) {
            System.out.println("PC was booked by another user!");
            return;
        }
        try (Connection conn = DBContext.getInstance().getConnection()) {

            Bookings booking = new Bookings();
            booking.setUserId(userId);
            booking.setPcId(pcId);
            booking.setStartTime(start);
            booking.setEndTime(end);
            booking.setStatus(BookingStatus.PENDING.name());

            int bookingId = bookingDAO.insertBooking(conn, booking);

            if (bookingId == -1) {
                System.out.println("Booking failed!");
                return;
            }
            System.out.println("Booking sent! Waiting for staff...");
            System.out.println("Booking ID: " + bookingId);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void approveBooking(int bookingId) {

        Bookings booking = bookingDAO.findById(bookingId);

        if (booking == null) {
            System.out.println("Booking not found!");
            return;
        }

        PC pc = pcDAO.findById(booking.getPcId());

        double hours = Duration.between(
                booking.getStartTime(),
                booking.getEndTime()
        ).toMinutes() / 60.0;
        double total = hours * pc.getPricePerHour();
        try (Connection conn = DBContext.getInstance().getConnection()) {
            conn.setAutoCommit(false);
            double balance = userDAO.getBalance(conn, booking.getUserId());

            if (balance < total) {
                System.out.println(" Not enough balance");
                conn.rollback();
                return;
            }
            userDAO.updateBalance(conn, booking.getUserId(), balance - total);

            transactionService.log(conn, booking.getUserId(), -total, TransactionType.PAY);

            booking.setStatus(BookingStatus.CONFIRMED.name());
            bookingDAO.updateBooking(booking);

            conn.commit();

            System.out.println("Booking approved!");
            System.out.println("Total: " + total);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void startUsing(int bookingId) {
        Bookings booking = bookingDAO.findById(bookingId);
        if (booking == null) {
            System.out.println("Booking not found!");
            return;
        }

        booking.setStatus(BookingStatus.SERVING.name());
        bookingDAO.updateBooking(booking);
        PC pc = pcDAO.findById(booking.getPcId());
        pc.setStatus(PcStatus.USING);
        pcDAO.updateComputer(pc);

        System.out.println("PC is now in use!");
    }
    public void completeBooking(int bookingId) {

        Bookings booking = bookingDAO.findById(bookingId);

        if (booking == null) {
            System.out.println("Booking not found!");
            return;
        }

        booking.setStatus(BookingStatus.COMPLETED.name());
        bookingDAO.updateBooking(booking);

        PC pc = pcDAO.findById(booking.getPcId());
        pc.setStatus(PcStatus.AVAILABLE);
        pcDAO.updateComputer(pc);

        System.out.println("Completed!");
    }
    public boolean checkConflict(int pcId, LocalDateTime start, LocalDateTime end) {

        List<Bookings> list = bookingDAO.findByPcId(pcId);

        for (Bookings b : list) {

            if (!b.getStatus().equals(BookingStatus.CONFIRMED.name()) &&
                    !b.getStatus().equals(BookingStatus.SERVING.name())) continue;

            if (!(end.isBefore(b.getStartTime()) || start.isAfter(b.getEndTime()))) {
                return true;
            }
        }
        return false;
    }
    public Bookings findById(int id) {
        return bookingDAO.findById(id);
    }

    public List<Bookings> getByStatus(BookingStatus status) {
        return bookingDAO.findByStatus(status.name());
    }

    public List<Bookings> getAll() {
        return bookingDAO.findAll();
    }

    public void update(Bookings booking) {
        bookingDAO.updateBooking(booking);
    }
    public List<Bookings> getActiveBookingsByUser(int userId) {
        return bookingDAO.findActiveByUser(userId);
    }
}