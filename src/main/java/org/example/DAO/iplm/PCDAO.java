package org.example.DAO.iplm;

import org.example.DAO.Interface.IPC;
import org.example.ENUM.PcStatus;
import org.example.Model.PC;
import org.example.Model.Zone;
import org.example.config.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PCDAO implements IPC {

    @Override
    public void addComputer(PC pc) {
        String sql = "INSERT INTO pcs(pc_number,zone_id,config,price_per_hour,status) VALUES(?,?,?,?,?)";
        try (Connection conn = DBContext.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pc.getPcNumber());
            ps.setInt(2, pc.getZone().getId());
            ps.setString(3, pc.getConfig());
            ps.setDouble(4, pc.getPricePerHour());
            ps.setString(5, String.valueOf(pc.getStatus()));
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateComputer(PC pc) {
        String sql = "UPDATE pcs SET pc_number=?, zone_id=?, config=?, price_per_hour=?, status=? WHERE id=?";
        try (Connection conn = DBContext.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pc.getPcNumber());
            ps.setInt(2, pc.getZone().getId());
            ps.setString(3, pc.getConfig());
            ps.setDouble(4, pc.getPricePerHour());
            ps.setString(5, String.valueOf(pc.getStatus()));
            ps.setInt(6, pc.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean deleteComputer(int id) {
        String sql = "DELETE FROM pcs WHERE id=?";
        try (Connection conn = DBContext.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public PC findById(int id) {
        String sql = "SELECT p.*, z.id AS zid, z.zone_name, z.description, z.price_multiplier FROM pcs p JOIN zones z ON p.zone_id = z.id WHERE p.id = ?";
        try (Connection conn = DBContext.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapPC(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<PC> findAll() {
        List<PC> list = new ArrayList<>();
        String sql = "SELECT p.*, z.id AS zid, z.zone_name, z.description, z.price_multiplier FROM pcs p JOIN zones z ON p.zone_id = z.id";
        try (Connection conn = DBContext.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapPC(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<PC> findByZone(int zoneId) {
        List<PC> list = new ArrayList<>();
        String sql = "SELECT p.*, z.id AS zid, z.zone_name, z.description, z.price_multiplier FROM pcs p JOIN zones z ON p.zone_id = z.id WHERE z.id = ?";
        try (Connection conn = DBContext.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, zoneId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapPC(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<PC> findAvailableByZone(int zoneId, LocalDateTime start, LocalDateTime end) {
        List<PC> list = new ArrayList<>();
        String sql = """
    SELECT p.*, z.id AS zid, z.zone_name, z.description, z.price_multiplier
    FROM pcs p
    JOIN zones z ON p.zone_id = z.id
    WHERE z.id = ?
    AND p.status = 'AVAILABLE'
    AND NOT EXISTS (
        SELECT 1
        FROM bookings b
        WHERE b.pc_id = p.id
        AND b.status IN ('PENDING','CONFIRMED')
        AND (? < b.end_time AND ? > b.start_time)
    )
    """;
        try (Connection conn = DBContext.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, zoneId);
            ps.setTimestamp(2, Timestamp.valueOf(start));
            ps.setTimestamp(3, Timestamp.valueOf(end));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapPC(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    private PC mapPC(ResultSet rs) throws Exception {
        Zone zone = new Zone();
        zone.setId(rs.getInt("zid"));
        zone.setZoneName(rs.getString("zone_name"));
        zone.setDescription(rs.getString("description"));
        zone.setPriceMultiplier(rs.getDouble("price_multiplier"));

        PC pc = new PC();
        pc.setId(rs.getInt("id"));
        pc.setPcNumber(rs.getString("pc_number"));
        pc.setZone(zone);
        pc.setConfig(rs.getString("config"));
        pc.setPricePerHour(rs.getDouble("price_per_hour"));
        pc.setStatus(PcStatus.valueOf(rs.getString("status")));
        return pc;
    }
}