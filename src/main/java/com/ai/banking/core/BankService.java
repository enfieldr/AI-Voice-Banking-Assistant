package com.ai.banking.core;

import com.ai.banking.model.Account;
import com.ai.banking.model.Transaction;
import com.ai.banking.core.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BankService {
    private DatabaseManager databaseManager;

    public BankService(DatabaseManager databaseManager) {
        this.databaseManager = databaseManager;
    }

    public double checkBalance(int userId) {
        double balance = 0.0;
        String query = "SELECT balance FROM accounts WHERE user_id = ?";

        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                balance = resultSet.getDouble("balance");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return balance;
    }

    public boolean transferFunds(int fromAccount, int toAccount, double amount) {
        String query = "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";
        String query2 = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";
        boolean success = false;

        try (Connection connection = databaseManager.getConnection()) {
            connection.setAutoCommit(false);

            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setDouble(1, amount);
                statement.setInt(2, fromAccount);
                statement.executeUpdate();
            }

            try (PreparedStatement statement = connection.prepareStatement(query2)) {
                statement.setDouble(1, amount);
                statement.setInt(2, toAccount);
                statement.executeUpdate();
            }

            connection.commit();
            success = true;
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                if (databaseManager.getConnection() != null) {
                    databaseManager.getConnection().rollback();
                }
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
        }

        return success;
    }

    public List<Transaction> getTransactionHistory(int userId, int limit) {
        List<Transaction> transactions = new ArrayList<>();
        String query = "SELECT * FROM transactions WHERE account_id IN (SELECT account_id FROM accounts WHERE user_id = ?) ORDER BY timestamp DESC LIMIT ?";

        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);
            statement.setInt(2, limit);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Transaction transaction = new Transaction();
                transaction.setTxnId(resultSet.getInt("txn_id"));
                transaction.setAccountId(resultSet.getInt("account_id"));
                transaction.setAmount(resultSet.getDouble("amount"));
                transaction.setType(resultSet.getString("type"));
                transaction.setTimestamp(resultSet.getTimestamp("timestamp"));
                transaction.setRecipient(resultSet.getString("recipient"));
                transactions.add(transaction);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return transactions;
    }
}