package org.example.Service;

import org.example.DAO.Interface.IOrder;
import org.example.DAO.Interface.IOrderItems;
import org.example.DAO.Interface.IUser;
import org.example.DAO.iplm.MenuItemDAO;
import org.example.DAO.iplm.OrderDAO;
import org.example.DAO.iplm.OrderItemsDAO;
import org.example.DAO.iplm.UserDAO;
import org.example.ENUM.OrderStatus;
import org.example.ENUM.TransactionType;
import org.example.Model.MenuItems;
import org.example.Model.Order;
import org.example.Model.OrderItems;
import org.example.Model.Bookings;
import org.example.config.DBContext;
import org.example.util.InputUtil;

import java.sql.Connection;
import java.util.List;

public class OrderService {

    private final IOrder orderDAO = new OrderDAO();
    private final IOrderItems itemDAO = new OrderItemsDAO();
    private final IUser userDAO = new UserDAO();
    private final MenuItemDAO menuItemDAO = new MenuItemDAO();
    private final BookingService bookingService = new BookingService();
    private final TransactionService transactionService = new TransactionService();
    public void orderFood(int userId, int bookingId) {
        Connection conn = null;

        try {
            conn = DBContext.getInstance().getConnection();
            conn.setAutoCommit(false);
            Bookings booking = bookingService.findById(bookingId);

            if (booking == null) {
                System.out.println("Booking not found!");
                conn.rollback();
                return;
            }

            if (!booking.getStatus().equals("CONFIRMED") &&
                    !booking.getStatus().equals("SERVING")) {
                System.out.println("Booking chưa hợp lệ!");
                conn.rollback();
                return;
            }
            int menuItemId = InputUtil.getInt("Food ID: ");
            int quantity = InputUtil.getInt("Quantity: ");

            if (quantity <= 0) {
                System.out.println("Invalid quantity!");
                conn.rollback();
                return;
            }
            MenuItems menu = menuItemDAO.findById(menuItemId);
            if (menu == null) {
                System.out.println("Food not found!");
                conn.rollback();
                return;
            }
            if (menu.getStock() < quantity) {
                System.out.println("Not enough stock!");
                conn.rollback();
                return;
            }
            double price = menu.getPrice();
            double total = price * quantity;
            double balance = userDAO.getBalance(conn, userId);
            if (balance < total) {
                System.out.println("Not enough balance!");
                conn.rollback();
                return;
            }
            Order order = new Order();
            order.setBookingId(bookingId);
            order.setStatus(OrderStatus.PAID.name());

            int orderId = orderDAO.insertOrder(conn, order);

            if (orderId == -1) {
                conn.rollback();
                throw new RuntimeException("Insert order failed");
            }
            OrderItems item = new OrderItems();
            item.setOrderId(orderId);
            item.setMenuItemId(menuItemId);
            item.setQuantity(quantity);
            item.setPrice(price);

            itemDAO.insertOrderItem(conn, item);
            menu.setStock(menu.getStock() - quantity);
            menuItemDAO.updateItem(menu);
            userDAO.updateBalance(conn, userId, balance - total);
            transactionService.log(conn, userId, -total, TransactionType.ORDER);

            conn.commit();
            System.out.println("Order success!");

        } catch (Exception e) {
            try {
                if (conn != null) conn.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            System.out.println("Order failed!");
        } finally {
            try {
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}