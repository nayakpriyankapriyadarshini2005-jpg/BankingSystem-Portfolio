package com.priyanka.bankingsystem.controller;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.priyanka.bankingsystem.dto.AccountRequest;
import com.priyanka.bankingsystem.dto.DepositRequest;
import com.priyanka.bankingsystem.dto.LoginRequest;
import com.priyanka.bankingsystem.dto.TransferRequest;
import com.priyanka.bankingsystem.dto.WithdrawRequest;
import com.priyanka.bankingsystem.service.AccountService;

@CrossOrigin(origins = "http://localhost:5173")

@RestController
public class BankingController {

    private final AccountService accountService;

    public BankingController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/")
    public String home() {
        return "Banking System is Running Successfully!";
    }

    @GetMapping("/accounts")
    public List<Map<String, Object>> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    @GetMapping("/accounts/{accountNumber}")
    public List<Map<String, Object>> getAccountByNumber(
            @PathVariable int accountNumber) {

        return accountService.getAccountByNumber(accountNumber);
    }

    @PostMapping("/accounts")
public ResponseEntity<String> createAccount(
        @RequestBody AccountRequest request) {

    int result = accountService.createAccount(
            request.getAccountNumber(),
            request.getAccountHolderName(),
            request.getPin(),
            request.getBalance()
    );

    if (result == -1) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Account number already exists!");
    }

    if (result == -2) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Initial balance cannot be negative!");
    }

    if (result == -3) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("PIN must be exactly 4 digits!");
    }

    if (result == -4) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Account holder name cannot be empty!");
    }

    if (result > 0) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Account created successfully!");
    }

    return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body("Failed to create account!");
}
   @PostMapping("/accounts/{accountNumber}/deposit")
public ResponseEntity<String> depositMoney(
        @PathVariable int accountNumber,
        @RequestBody DepositRequest request) {

    if (request.getAmount() <= 0) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Invalid deposit amount!");
    }

    int result = accountService.depositMoney(
            accountNumber,
            request.getAmount()
    );

    if (result > 0) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Money deposited successfully!");
    }

    return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body("Account not found!");
}
    @PostMapping("/accounts/{accountNumber}/withdraw")
public ResponseEntity<String> withdrawMoney(
        @PathVariable int accountNumber,
        @RequestBody WithdrawRequest request) {

    if (request.getAmount() <= 0) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Invalid withdrawal amount!");
    }

    int result = accountService.withdrawMoney(
            accountNumber,
            request.getAmount()
    );

    if (result > 0) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Money withdrawn successfully!");
    }

    return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body("Withdrawal failed! Check account number or available balance.");
}
@PostMapping("/login")
public ResponseEntity<String> login(
        @RequestBody LoginRequest request) {

    int result = accountService.login(
            request.getAccountNumber(),
            request.getPin()
    );

    if (result == -1) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Invalid account number!");
    }

    if (result == -4) {
    return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body("Account does not exist!");
}

    if (result == -2) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("PIN must be exactly 4 digits!");
    }

    if (result == -3) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body("Login blocked! Too many failed attempts. Try again after 5 minutes.");
    }

    if (result == 1) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Login successful!");
    }

    return ResponseEntity
            .status(HttpStatus.UNAUTHORIZED)
            .body("Invalid account number or PIN!");
}
@DeleteMapping("/accounts/{accountNumber}")
public String deleteAccount(@PathVariable int accountNumber) {

    int result = accountService.deleteAccount(accountNumber);

    if (result > 0) {
        return "Account deleted successfully!";
    }

    return "Account not found!";
}
    @GetMapping("/accounts/{accountNumber}/transactions")
    public List<Map<String, Object>> getTransactionHistory(
            @PathVariable int accountNumber) {

        return accountService.getTransactionHistory(accountNumber);
    }

   @PostMapping("/transfer")
public ResponseEntity<String> transfer(
        @RequestBody TransferRequest request) {

    if (request.getAmount() <= 0) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Invalid transfer amount!");
    }

    if (request.getSenderAccountNumber()
            == request.getReceiverAccountNumber()) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Sender and receiver accounts cannot be same!");
    }

    String result = accountService.transfer(
            request.getSenderAccountNumber(),
            request.getReceiverAccountNumber(),
            request.getAmount()
    );

    if (result.equals("Transfer successful")) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(result);
    }

    if (result.equals(
            "Transfer failed. Insufficient balance or sender account not found")) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(result);
    }

    return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(result);
}
}