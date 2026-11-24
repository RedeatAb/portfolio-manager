package com.pluralsight.finance;

import java.math.BigDecimal;

// A bank account is Valuable, but it is NOT an Asset
public class BankAccount implements Valuable {

    // Account details
    private int accountNumber;
    private String name;
    private BigDecimal balance; // money you have (BigDecimal is exact for money)

    // Constructor: matches new BankAccount(123, "Pam", new BigDecimal("12500"))
    public BankAccount(int accountNumber, String name, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    // Getters
    public int getAccountNumber() { return accountNumber; }
    public String getName() { return name; }
    public BigDecimal getBalance() { return balance; }

    // Add money to the account
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance = balance.add(BigDecimal.valueOf(amount));
    }

    // Take money out, but never more than the balance
    public void withdraw(double amount) {
        BigDecimal amt = BigDecimal.valueOf(amount);
        if (amount <= 0 || amt.compareTo(balance) > 0) {
            System.out.println("Withdrawal rejected: invalid amount or insufficient funds.");
            return;
        }
        balance = balance.subtract(amt);
    }

    // From Valuable: money in the bank ADDS to net worth
    @Override
    public double getValue() {
        return balance.doubleValue();
    }
    // BankAccount.java
    @Override
    public String toString() {
        return "Bank account #" + accountNumber + " (" + name + ", $" + getValue() + ")";
    }
}