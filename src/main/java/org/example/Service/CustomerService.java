package org.example.Service;

import org.example.DAO.Interface.*;
import org.example.DAO.iplm.*;
import org.example.ENUM.TransactionType;
import org.example.Model.*;
import org.example.config.DBContext;
import org.example.util.InputUtil;

import java.sql.Connection;
import java.time.LocalDateTime;

public class CustomerService {
    private final IBooking bookingDAO = new BookingDAO();
    private final IPC pcDAO = new PCDAO();
    private final IOrder orderDAO = new OrderDAO();
    private final IOrderItems orderItemsDAO = new OrderItemsDAO();
    private final IMenuItem menuItemDAO = new MenuItemDAO();
    public void createBooking(int userId) {
        int pcId = InputUtil.getInt("PC ID: ");
        LocalDateTime start = InputUtil.getDateTime("Start: ");
        LocalDateTime end = InputUtil.getDateTime("End: ");
        if (end.isBefore(start)) {
            System.out.println("End time must be after start time!");
            return;
        }
        try (Connection conn = DBContext.getInstance().getConnection()) {
            PC pc = pcDAO.findById(pcId);
            if (pc == null) {
                System.out.println("PC not found!");
                return;
            }
            Bookings b = new Bookings();
            b.setUserId(userId);
            b.setPcId(pcId);
            b.setStartTime(start);
            b.setEndTime(end);
            b.setStatus("PENDING");
            int bookingId = bookingDAO.insertBooking(conn, b);
            if (bookingId == -1) {
                System.out.println("Booking failed!");
                return;
            }
            System.out.println("Booking sent! ID: " + bookingId);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void createOrder(int bookingId) {
        int foodId = InputUtil.getInt("Food ID: ");
        int quantity = InputUtil.getInt("Quantity: ");
        MenuItems menu = menuItemDAO.findById(foodId);
        if (menu == null) {
            System.out.println("Food not found!");
            return;
        }
        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        if (menu.getStock() < quantity) {
            System.out.println("Not enough stock!");
            return;
        }
        double price = menu.getPrice();
        try (Connection conn = DBContext.getInstance().getConnection()) {
            Order order = new Order();
            order.setBookingId(bookingId);
            order.setStatus("PENDING");
            int orderId = orderDAO.insertOrder(conn, order);
            if (orderId == -1) {
                System.out.println("Order failed!");
                return;
            }
            OrderItems item = new OrderItems();
            item.setOrderId(orderId);
            item.setMenuItemId(foodId);
            item.setQuantity(quantity);
            item.setPrice(price);
            orderItemsDAO.insertOrderItem(conn, item);
            System.out.println("Order sent! Waiting for staff...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
