package com.pluralsight.finance;

// A House IS-A Asset (inherits description, dateAcquired, originalCost)
public class House extends Asset {

    // Fields only a house has
    private int yearBuilt;
    private int squareFeet;
    private int lotSize;
    private int condition; // 1 = excellent, 2 = good, 3 = fair, 4 = poor

    // Constructor: pass the shared fields up to Asset, then set the house fields
    public House(String description, String dateAcquired, double originalCost,
                 int yearBuilt, int squareFeet, int lotSize, int condition) {
        super(description, dateAcquired, originalCost);
        this.yearBuilt = yearBuilt;
        this.squareFeet = squareFeet;
        this.lotSize = lotSize;
        this.condition = condition;
    }

    // Getters
    public int getYearBuilt() { return yearBuilt; }
    public int getSquareFeet() { return squareFeet; }
    public int getLotSize() { return lotSize; }
    public int getCondition() { return condition; }

    // House value: price per square foot (based on condition) + 25 cents per square foot of lot
    // (swap in your workbook's formula if it's different)
    @Override
    public double getValue() {
        double pricePerSquareFoot;
        switch (condition) {
            case 1: pricePerSquareFoot = 180.00; break; // excellent
            case 2: pricePerSquareFoot = 130.00; break; // good
            case 3: pricePerSquareFoot = 90.00;  break; // fair
            default: pricePerSquareFoot = 80.00;        // poor
        }
        return squareFeet * pricePerSquareFoot + lotSize * 0.25;
    }

    @Override
    public String toString() {
        return "House: " + getDescription() + " ($" + getValue() + ")";
    }
}
