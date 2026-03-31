package org.example.DAO.iplm;

import org.example.DAO.Interface.ITransaction;
import org.example.ENUM.TransactionType;
import org.example.Model.Transaction;
import org.example.config.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO implements ITransaction {
    @Override
    public void insert(Connection conn, Transaction t) {
        String sql = """
            INSERT INTO transactions(user_id, amount, type, created_at)
            VALUES (?, ?, ?, ?)
        """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, t.getUserId());
            ps.setDouble(2, t.getAmount());
            ps.setString(3, t.getType().name());
            ps.setObject(4, t.getCreatedAt());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
