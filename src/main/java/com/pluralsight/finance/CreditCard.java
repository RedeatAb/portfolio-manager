package com.pluralsight.finance;

import java.math.BigDecimal;

// A credit card is Valuable, but it is NOT an Asset
public class CreditCard implements Valuable {

    // Card details
    private int accountNumber;
    private String name;
    private BigDecimal balance; // money you OWE

    // Constructor
    public CreditCard(int accountNumber, String name, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    // Getters
    public int getAccountNumber() { return accountNumber; }
    public String getName() { return name; }
    public BigDecimal getBalance() { return balance; }

    // Buying something: you owe more
    public void charge(double amount) {
        if (amount <= 0) {
            System.out.println("Charge amount must be positive.");
            return;
        }
        balance = balance.add(BigDecimal.valueOf(amount));
    }

    // Paying the card: you owe less (can't pay more than you owe)
    public void pay(double amount) {
        BigDecimal amt = BigDecimal.valueOf(amount);
        if (amount <= 0 || amt.compareTo(balance) > 0) {
            System.out.println("Payment rejected: invalid amount or more than you owe.");
            return;
        }
        balance = balance.subtract(amt);
    }

    // From Valuable: debt counts AGAINST net worth, so return a negative number
    @Override
    public double getValue() {
        return balance.negate().doubleValue();
    }

    // How this item prints
    @Override
    public String toString() {
        return "Credit card #" + accountNumber + " (" + name + ", $" + getValue() + ")";
    }

}