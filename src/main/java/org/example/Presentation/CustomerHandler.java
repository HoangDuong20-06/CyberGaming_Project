package org.example.Presentation;

import org.example.ENUM.BookingStatus;
import org.example.ENUM.OrderStatus;
import org.example.Model.*;
import org.example.Service.*;
import org.example.util.InputUtil;
import org.example.util.SessionUtil;

import java.time.LocalDateTime;
import java.util.List;

public class CustomerHandler {

    private final BookingService bookingService = new BookingService();
    private final PCService pcService = new PCService();
    private final MenuItemService menuItemService = new MenuItemService();
    private final OrderService orderService = new OrderService();
    private final TransactionService transactionService = new TransactionService();

    public void viewAvailablePC() {
        int zoneId = InputUtil.getInt("Enter zone ID: ");

        LocalDateTime start = LocalDateTime.now();
        LocalDateTime end;
        while (true) {
            end = InputUtil.getDateTime("End time: ");
            if (end.isBefore(start)) {
                System.out.println("Invalid time!");
            } else {
                break;
            }
        }
        List<PC> list = pcService.getAvailableByZone(zoneId, start, end);
        if (list.isEmpty()) {
            System.out.println("No available PC!");
            return;
        }

        list.forEach(System.out::println);
    }
    public void bookPC() {
        int userId = SessionUtil.getCurrentUser().getId();
        bookingService.bookPC(userId);
    }

    public void orderFood() {
        int userId = SessionUtil.getCurrentUser().getId();
        List<Bookings> list = bookingService.getActiveBookingsByUser(userId);
        if (list.isEmpty()) {
            System.out.println("Please book PC before order!");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }

        int choice = InputUtil.getInt("Choose booking: ");
        Bookings booking = list.get(choice - 1);

        orderService.orderFood(userId, booking.getId());
    }

    public void deposit() {
        double amount = InputUtil.getDouble("Amount: ");
        int userId = SessionUtil.getCurrentUser().getId();
        transactionService.createDepositRequest(userId, amount);
        System.out.println("Deposited!");
    }
}
