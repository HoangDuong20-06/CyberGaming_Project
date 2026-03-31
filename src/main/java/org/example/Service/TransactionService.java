package org.example.Service;

import org.example.DAO.Interface.ITransaction;
import org.example.DAO.Interface.IUser;
import org.example.DAO.iplm.TransactionDAO;
import org.example.DAO.iplm.UserDAO;
import org.example.ENUM.TransactionType;
import org.example.Model.Transaction;
import org.example.config.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;

public class TransactionService {
    private final IUser userDAO = new UserDAO();
    private static final ITransaction transactionDAO = new TransactionDAO();
    public void log(Connection conn, int userId, double amount, TransactionType type) {

        String sql = """
        INSERT INTO transactions(user_id, amount, type, created_at, status)
        VALUES (?, ?, ?, NOW(), ?)
    """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setDouble(2, amount);
            ps.setString(3, type.name());
            ps.setString(4, "SUCCESS");

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void createDepositRequest(int userId, double amount) {

        try (Connection conn = DBContext.getInstance().getConnection()) {
            Transaction t = new Transaction();
            t.setUserId(userId);
            t.setAmount(amount);
            t.setType(TransactionType.DEPOSIT);
            t.setStatus("PENDING");
            t.setCreatedAt(LocalDateTime.now());
            transactionDAO.insert(conn, t);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void pay(int userId, double amount) {

        Connection conn = null;

        try {
            conn = DBContext.getInstance().getConnection();
            conn.setAutoCommit(false);

            double balance = userDAO.getBalance(conn, userId);

            if (balance < amount) {
                System.out.println("Not enough balance!");
                conn.rollback();
                return;
            }
            userDAO.updateBalance(conn, userId, balance - amount);
            log(conn, userId, -amount, TransactionType.PAY);
            conn.commit();

        } catch (Exception e) {
            try {
                if (conn != null) conn.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
