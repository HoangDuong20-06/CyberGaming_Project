package org.example.DAO.iplm;

import org.example.DAO.Interface.IZone;
import org.example.Model.PC;
import org.example.Model.Zone;
import org.example.config.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ZoneDAO implements IZone {
    @Override
    public Zone findById(int id) {

        String sql = "SELECT * FROM zones WHERE id=?";

        try(Connection conn = DBContext.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1,id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                Zone z = new Zone();
                z.setId(rs.getInt("id"));
                z.setZoneName(rs.getString("zone_name"));
                z.setDescription(rs.getString("description"));
                z.setPriceMultiplier(rs.getDouble("price_multiplier"));
                return z;
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return null;
    }
    @Override
    public List<Zone> findAll() {

        List<Zone> list = new ArrayList<>();

        String sql = "SELECT * FROM zones";

        try(Connection conn = DBContext.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while(rs.next()){
                Zone z = new Zone();
                z.setId(rs.getInt("id"));
                z.setZoneName(rs.getString("zone_name"));
                z.setDescription(rs.getString("description"));
                z.setPriceMultiplier(rs.getDouble("price_multiplier"));

                list.add(z);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }
}
