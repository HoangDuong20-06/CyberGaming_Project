package org.example.DAO.iplm;

import org.example.DAO.Interface.IBooking;
import org.example.Model.Bookings;
import org.example.config.DBContext;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO implements IBooking {

    @Override
    public int insertBooking(Connection conn, Bookings b) {
        String sql = "INSERT INTO bookings (user_id, pc_id, start_time, end_time, status) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, b.getUserId());
            ps.setInt(2, b.getPcId());
            ps.setObject(3, b.getStartTime());
            ps.setObject(4, b.getEndTime());
            ps.setString(5, b.getStatus());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    @Override
    public Bookings findById(int id) {
        String sql = "SELECT id, user_id, pc_id, start_time, end_time, status FROM bookings WHERE id = ?";
        try (Connection conn = DBContext.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapBooking(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Bookings> findAll() {
        List<Bookings> list = new ArrayList<>();
        String sql = "SELECT id, user_id, pc_id, start_time, end_time, status FROM bookings";
        try (Connection conn = DBContext.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapBooking(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Bookings> findByStatus(String status) {
        List<Bookings> list = new ArrayList<>();
        String sql = "SELECT id, user_id, pc_id, start_time, end_time, status FROM bookings WHERE status = ?";
        try (Connection conn = DBContext.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapBooking(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Bookings> findByPcId(int pcId) {
        List<Bookings> list = new ArrayList<>();
        String sql = "SELECT id, user_id, pc_id, start_time, end_time, status FROM bookings WHERE pc_id = ?";
        try (Connection conn = DBContext.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pcId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapBooking(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void updateBooking(Bookings b) {
        String sql = "UPDATE bookings SET user_id = ?, pc_id = ?, start_time = ?, end_time = ?, status = ? WHERE id = ?";
        try (Connection conn = DBContext.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, b.getUserId());
            ps.setInt(2, b.getPcId());
            ps.setObject(3, b.getStartTime());
            ps.setObject(4, b.getEndTime());
            ps.setString(5, b.getStatus());
            ps.setInt(6, b.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateStatus(Connection conn, int id, String status) {
        String sql = "UPDATE bookings SET status = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public boolean checkAvailable(Connection conn, int pcId, LocalDateTime start, LocalDateTime end) {
        String sql = "SELECT COUNT(*) FROM bookings WHERE pc_id = ? AND status IN ('CONFIRMED', 'SERVING') AND NOT (end_time <= ? OR start_time >= ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pcId);
            ps.setObject(2, start);
            ps.setObject(3, end);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1) == 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Bookings> getPendingBookings(Connection conn) {
        List<Bookings> list = new ArrayList<>();
        String sql = "SELECT id, user_id, pc_id, start_time, end_time, status FROM bookings WHERE status = 'PENDING'";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapBooking(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    @Override
    public List<Bookings> findActiveByUser(int userId) {
        List<Bookings> list = new ArrayList<>();
        String sql = """
        SELECT * FROM bookings
        WHERE user_id = ?
        AND status IN ('CONFIRMED', 'SERVING')
    """;
        try (Connection conn = DBContext.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Bookings b = new Bookings();
                b.setId(rs.getInt("id"));
                b.setUserId(rs.getInt("user_id"));
                b.setPcId(rs.getInt("pc_id"));
                b.setStartTime(rs.getObject("start_time", LocalDateTime.class));
                b.setEndTime(rs.getObject("end_time", LocalDateTime.class));
                b.setStatus(rs.getString("status"));
                list.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    private Bookings mapBooking(ResultSet rs) throws Exception {
        Bookings b = new Bookings();
        b.setId(rs.getInt("id"));
        b.setUserId(rs.getInt("user_id"));
        b.setPcId(rs.getInt("pc_id"));
        b.setStartTime(rs.getObject("start_time", LocalDateTime.class));
        b.setEndTime(rs.getObject("end_time", LocalDateTime.class));
        b.setStatus(rs.getString("status"));
        return b;
    }
}