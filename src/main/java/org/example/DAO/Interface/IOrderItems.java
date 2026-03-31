package org.example.DAO.Interface;

import org.example.Model.OrderItems;

import java.sql.Connection;

public interface IOrderItems {
    void insertOrderItem(Connection conn, OrderItems item);
}
