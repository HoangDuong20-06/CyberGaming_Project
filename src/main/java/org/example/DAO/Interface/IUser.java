package org.example.DAO.Interface;

import org.example.Model.User;

import java.sql.Connection;

public interface IUser {
    void register(User user);
    User login(String username, String password);
    User findByUsername(String username);
    double getBalance(Connection conn, int userId);
    boolean updateBalance(Connection conn, int userId, double newBalance);
}
