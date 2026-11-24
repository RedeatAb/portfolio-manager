package com.pluralsight.finance;

// Jewelry IS-A Asset
public class Jewelry extends Asset {

    // Field only jewelry has
    private double karat;

    // Constructor: shared fields go to Asset, karat stays here
    public Jewelry(String description, String dateAcquired, double originalCost, double karat) {
        super(description, dateAcquired, originalCost);
        this.karat = karat;
    }

    // Getter
    public double getKarat() { return karat; }

    // Jewelry value: a simple estimate based on karat out of 24

    @Override
    public double getValue() {
        return getOriginalCost() * (karat / 24.0);
    }

    @Override
    public String toString() {
        return "Jewelry: " + getDescription() + " ($" + getValue() + ")";
    }
}
