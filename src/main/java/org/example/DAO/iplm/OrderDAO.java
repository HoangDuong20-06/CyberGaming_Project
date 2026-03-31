package org.example.DAO.iplm;

import org.example.DAO.Interface.IOrder;
import org.example.Model.Order;
import org.example.config.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO implements IOrder {
    @Override
    public int insertOrder(Connection conn, Order order) {

        String sql = "INSERT INTO orders(booking_id, status) VALUES (?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, order.getBookingId());
            ps.setString(2, order.getStatus());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }

    @Override
    public Order findById(Connection conn, int id) {

        String sql = "SELECT * FROM orders WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Order o = new Order();
                o.setId(rs.getInt("id"));
                o.setBookingId(rs.getInt("booking_id"));
                o.setStatus(rs.getString("status"));
                return o;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void updateStatus(Connection conn, int id, String status) {

        String sql = "UPDATE orders SET status=? WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Order> getPendingOrders(Connection conn) {

        List<Order> list = new ArrayList<>();

        String sql = "SELECT * FROM orders WHERE status='PENDING'";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Order o = new Order();
                o.setId(rs.getInt("id"));
                o.setBookingId(rs.getInt("booking_id"));
                o.setStatus(rs.getString("status"));
                list.add(o);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
