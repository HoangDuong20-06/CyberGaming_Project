package org.example.DAO.iplm;

import org.example.DAO.Interface.IOrderItems;
import org.example.Model.OrderItems;
import org.example.config.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class OrderItemsDAO implements IOrderItems {
    @Override
    public void insertOrderItem(Connection conn, OrderItems item) {

        String sql = """
        INSERT INTO order_items(order_id, menu_item_id, quantity, price)
        VALUES (?, ?, ?, ?)
    """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, item.getOrderId());
            ps.setInt(2, item.getMenuItemId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getPrice());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
