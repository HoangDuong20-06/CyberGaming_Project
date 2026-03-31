package org.example.DAO.Interface;

import org.example.Model.Order;

import java.sql.Connection;
import java.util.List;

public interface IOrder {
    int insertOrder(Connection conn, Order order);

    Order findById(Connection conn, int id);

    void updateStatus(Connection conn, int id, String status);

    List<Order> getPendingOrders(Connection conn);
}
