package com.priyanka.bankingsystem.service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.priyanka.bankingsystem.repository.AccountRepository;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    private final Map<Integer, Integer> failedAttempts =
        new ConcurrentHashMap<>();

private final Map<Integer, Long> lockedUntil =
        new ConcurrentHashMap<>();
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public List<Map<String, Object>> getAllAccounts() {
        return accountRepository.getAllAccounts();
    }

    public List<Map<String, Object>> getAccountByNumber(int accountNumber) {
        return accountRepository.getAccountByNumber(accountNumber);
    }

    public int createAccount(int accountNumber, String accountHolderName,
                         int pin, double balance) {

    if (accountRepository.accountExists(accountNumber) > 0) {
        return -1;
    }
    if (balance < 0) {
        return -2;
    }

    if (pin < 0 || pin > 99999999) {
    return -3;
}
    if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
    return -4;
}
    return accountRepository.createAccount(
            accountNumber,
            accountHolderName,
            pin,
            balance
    );
}

    // Deposit money and save transaction
    @Transactional
public int depositMoney(int accountNumber, double amount) {

    if (amount <= 0) {
        return 0;
    }

    int result = accountRepository.depositMoney(
            accountNumber,
            amount
    );

    if (result > 0) {
        accountRepository.addTransaction(
                accountNumber,
                "DEPOSIT",
                amount,
                "Money deposited"
        );
    }

    return result;
}
    // Withdraw money and save transaction
    @Transactional
    public int withdrawMoney(int accountNumber, double amount) {

        if (amount <= 0) {
            return 0;
        }

        int result = accountRepository.withdrawMoney(
                accountNumber,
                amount
        );

        if (result > 0) {
            accountRepository.addTransaction(
                    accountNumber,
                    "WITHDRAW",
                    amount,
                    "Money withdrawn"
            );
        }

        return result;
    }
    
// Login with account number and PIN
public int login(int accountNumber, int pin) {

    if (accountNumber <= 0) {
        return -1;
    }

    // Check whether account exists
    if (accountRepository.accountExists(accountNumber) == 0) {
        return -4;
    }

    if (pin < 0 || pin > 99999999) {
        return -2;
    }

    // Check whether account is locked
    Long lockTime = lockedUntil.get(accountNumber);

    if (lockTime != null) {

        if (System.currentTimeMillis() < lockTime) {
            return -3;
        }

        lockedUntil.remove(accountNumber);
        failedAttempts.remove(accountNumber);
    }

    int result = accountRepository.login(
            accountNumber,
            pin
    );

    // Correct login
    if (result > 0) {
        failedAttempts.remove(accountNumber);
        return 1;
    }

    // Wrong PIN
    int attempts = failedAttempts.getOrDefault(
            accountNumber, 0
    ) + 1;

    failedAttempts.put(accountNumber, attempts);

    // Lock after 3 failed attempts
    if (attempts >= 3) {

        long lockTimeUntil =
                System.currentTimeMillis()
                + (5 * 60 * 1000);

        lockedUntil.put(accountNumber, lockTimeUntil);

        return -3;
    }

    return 0;
}

// Delete account
@Transactional
public int deleteAccount(int accountNumber) {

    return accountRepository.deleteAccount(accountNumber);
}

    // Get transaction history
    public List<Map<String, Object>> getTransactionHistory(int accountNumber) {

        return accountRepository.getTransactionHistory(accountNumber);
    }
    @Transactional
public String transfer(int senderAccountNumber,
                       int receiverAccountNumber,
                       double amount) {

    if (senderAccountNumber == receiverAccountNumber) {
        return "Sender and receiver accounts cannot be same";
    }

    if (amount <= 0) {
        return "Invalid transfer amount";
    }

    // Check receiver first
    if (accountRepository.accountExists(receiverAccountNumber) == 0) {
        return "Receiver account not found";
    }

    int senderResult = accountRepository.withdrawMoney(
            senderAccountNumber,
            amount
    );

    if (senderResult <= 0) {
        return "Transfer failed. Insufficient balance or sender account not found";
    }

    int receiverResult = accountRepository.depositMoney(
            receiverAccountNumber,
            amount
    );

    if (receiverResult <= 0) {
        return "Receiver account not found";
    }

    accountRepository.addTransaction(
            senderAccountNumber,
            "TRANSFER",
            amount,
            "Transfer to account " + receiverAccountNumber
    );

    accountRepository.addTransaction(
            receiverAccountNumber,
            "TRANSFER_RECEIVED",
            amount,
            "Received from account " + senderAccountNumber
    );

    return "Transfer successful";
}
}