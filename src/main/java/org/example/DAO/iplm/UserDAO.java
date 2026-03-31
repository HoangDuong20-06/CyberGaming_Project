package org.example.DAO.iplm;

import org.example.DAO.Interface.IUser;
import org.example.ENUM.Role;
import org.example.Model.User;
import org.example.config.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO implements IUser {
    @Override
    public void register(User user) {
        String sql = "INSERT INTO users(username,password,full_name,phone,role,balance) VALUES(?,?,?,?,?,?)";
        try(Connection conn = DBContext.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1,user.getUsername());
            ps.setString(2,user.getPassword());
            ps.setString(3,user.getFullname());
            ps.setString(4,user.getPhonenumber());
            ps.setString(5,user.getRole().name());
            ps.setDouble(6,0);
            ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public User login(String username,String password){
        String sql="SELECT * FROM users WHERE username=? AND password=?";
        try(Connection conn=DBContext.getInstance().getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){

            ps.setString(1,username);
            ps.setString(2,password);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){
                User u=new User();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setRole(Role.valueOf(rs.getString("role")));
                u.setBalance(rs.getDouble("balance"));
                return u;
            }
        }catch(Exception e){e.printStackTrace();}
        return null;
    }

    @Override
    public User findByUsername(String username){
        String sql="SELECT * FROM users WHERE username=?";
        try(Connection conn=DBContext.getInstance().getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){

            ps.setString(1,username);
            ResultSet rs=ps.executeQuery();

            if(rs.next()){
                User u=new User();
                u.setId(rs.getInt("id"));
                return u;
            }
        }catch(Exception e){e.printStackTrace();}
        return null;
    }

    @Override
    public double getBalance(Connection conn, int userId) {

        String sql = "SELECT balance FROM users WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("balance");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    @Override
    public boolean updateBalance(Connection conn, int userId, double balance) {

        String sql = "UPDATE users SET balance=? WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, balance);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    private User mapUser(ResultSet rs) throws Exception {
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setUsername(rs.getString("username"));
        u.setPassword(rs.getString("password"));
        u.setFullname(rs.getString("full_name"));
        u.setPhonenumber(rs.getString("phone"));
        u.setRole(Role.valueOf(rs.getString("role")));
        u.setBalance(rs.getDouble("balance"));

        return u;
    }
}
