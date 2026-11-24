package com.pluralsight.finance;

// Abstract parent for fixed assets (houses, jewelry)
// It implements Valuable, so every subclass is Valuable too
public abstract class Asset implements Valuable {

    // Fields every fixed asset shares
    private String description;
    private String dateAcquired;
    private double originalCost;

    // Constructor: subclasses call this with super(...)
    public Asset(String description, String dateAcquired, double originalCost) {
        this.description = description;
        this.dateAcquired = dateAcquired;
        this.originalCost = originalCost;
    }

    // Getters
    public String getDescription() { return description; }
    public String getDateAcquired() { return dateAcquired; }
    public double getOriginalCost() { return originalCost; }

    // Abstract: no body here, each subclass calculates its own value
    @Override
    public abstract double getValue();
}