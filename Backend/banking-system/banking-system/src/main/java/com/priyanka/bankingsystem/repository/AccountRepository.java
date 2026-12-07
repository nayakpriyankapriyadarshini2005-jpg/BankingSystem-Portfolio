package com.priyanka.bankingsystem.repository;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AccountRepository {

    private final JdbcTemplate jdbcTemplate;

    public AccountRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Map<String, Object>> getAllAccounts() {

        String sql = "SELECT * FROM accounts";

        return jdbcTemplate.queryForList(sql);
    }

    public List<Map<String, Object>> getAccountByNumber(int accountNumber) {

        String sql = "SELECT * FROM accounts WHERE account_number = ?";

        return jdbcTemplate.queryForList(sql, accountNumber);
    }

    public int createAccount(int accountNumber, String accountHolderName,
                             int pin, double balance) {

        String sql = "INSERT INTO accounts " +
                     "(account_number, account_holder_name, pin, balance) " +
                     "VALUES (?, ?, ?, ?)";

        return jdbcTemplate.update(
                sql,
                accountNumber,
                accountHolderName,
                pin,
                balance
        );
    }
    public int accountExists(int accountNumber) {

    String sql = "SELECT COUNT(*) FROM accounts " +
                 "WHERE account_number = ?";

    return jdbcTemplate.queryForObject(
            sql,
            Integer.class,
            accountNumber
    );
}

    public int depositMoney(int accountNumber, double amount) {

        String sql = "UPDATE accounts " +
                     "SET balance = balance + ? " +
                     "WHERE account_number = ?";

        return jdbcTemplate.update(sql, amount, accountNumber);
    }

    public int withdrawMoney(int accountNumber, double amount) {

        String sql = "UPDATE accounts " +
                     "SET balance = balance - ? " +
                     "WHERE account_number = ? " +
                     "AND balance >= ?";

        return jdbcTemplate.update(
                sql,
                amount,
                accountNumber,
                amount
        );
    }
        // Login with account number and PIN
    public int login(int accountNumber, int pin) {

        String sql = "SELECT COUNT(*) FROM accounts " +
                     "WHERE account_number = ? AND pin = ?";

        return jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                accountNumber,
                pin
        );
    }
    // Delete account and its transactions
public int deleteAccount(int accountNumber) {

    String transactionSql =
            "DELETE FROM transactions WHERE account_number = ?";

    jdbcTemplate.update(
            transactionSql,
            String.valueOf(accountNumber)
    );

    String accountSql =
            "DELETE FROM accounts WHERE account_number = ?";

    return jdbcTemplate.update(
            accountSql,
            accountNumber
    );
}

    // Add transaction record
    public int addTransaction(int accountNumber,
                              String transactionType,
                              double amount,
                              String description) {

        String sql = "INSERT INTO transactions " +
                     "(account_number, transaction_type, amount, description) " +
                     "VALUES (?, ?, ?, ?)";

        return jdbcTemplate.update(
                sql,
                String.valueOf(accountNumber),
                transactionType,
                amount,
                description
        );
    }

    // Get transaction history
    public List<Map<String, Object>> getTransactionHistory(int accountNumber) {

        String sql = "SELECT * FROM transactions " +
                     "WHERE account_number = ? " +
                     "ORDER BY transaction_date DESC";

        return jdbcTemplate.queryForList(
                sql,
                String.valueOf(accountNumber)
        );
    }
}