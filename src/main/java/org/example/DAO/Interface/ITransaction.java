package org.example.DAO.Interface;

import org.example.Model.Transaction;

import java.sql.Connection;
import java.util.List;

public interface ITransaction {
    void insert(Connection conn, Transaction t);
}
