package com.pluralsight.finance;

import java.util.ArrayList;

// A Portfolio HOLDS Valuable things: houses, jewelry, bank accounts, credit cards
public class Portfolio {

    private String name;
    private String owner;
    private ArrayList<Valuable> items; // Valuable lets one list hold all four types

    // Constructor: start with an empty list
    public Portfolio(String name, String owner) {
        this.name = name;
        this.owner = owner;
        this.items = new ArrayList<>();
    }

    // Getters
    public String getName() { return name; }
    public String getOwner() { return owner; }
    public ArrayList<Valuable> getItems() { return items; }

    // Add anything Valuable to the portfolio
    public void add(Valuable item) {
        items.add(item);
    }

    // Net worth: add up every item's value (credit cards are negative, so they subtract)
    public double getValue() {
        double total = 0;
        for (Valuable item : items) {
            total += item.getValue();
        }
        return total;
    }

    // The item with the HIGHEST value (null if the portfolio is empty)
    public Valuable getMostValuable() {
        if (items.isEmpty()) {
            return null;
        }
        Valuable most = items.get(0);          // start with the first item
        for (Valuable item : items) {
            if (item.getValue() > most.getValue()) {
                most = item;                   // found a bigger one
            }
        }
        return most;
    }

    // The item with the LOWEST value, often the credit card with the biggest balance
    public Valuable getLeastValuable() {
        if (items.isEmpty()) {
            return null;
        }
        Valuable least = items.get(0);         // start with the first item
        for (Valuable item : items) {
            if (item.getValue() < least.getValue()) {
                least = item;                  // found a smaller one
            }
        }
        return least;
    }
}