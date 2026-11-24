package com.pluralsight;

import com.pluralsight.finance.*; // all classes in the finance package

import java.math.BigDecimal;

public class FinanceApplication {
    public static void main(String[] args) {


        BankAccount account1 = new BankAccount(123, "Pam", new BigDecimal("12500"));
        Valuable account2 = new BankAccount(456, "Gary", new BigDecimal("1500"));

        account1.deposit(100);


        System.out.println("Pam's account:  " + account1.getValue());
        System.out.println("Gary's account: " + account2.getValue());


        Portfolio portfolio = new Portfolio("Family", "Pam");


        portfolio.add(new House("123 Elm St", "2018-05-01", 250000, 1995, 2000, 8000, 2));
        portfolio.add(new Jewelry("Grandma's ring", "2010-12-25", 3000, 18));
        portfolio.add(account1);
        portfolio.add(new CreditCard(789, "Pam", new BigDecimal("1840")));

        // Print the results
        System.out.println("\nNet worth:      $" + portfolio.getValue());
        System.out.println("Most valuable:  " + portfolio.getMostValuable());
        System.out.println("Least valuable: " + portfolio.getLeastValuable());
    }
}