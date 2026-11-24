package com.pluralsight.finance;

// Interface: a promise that anything "Valuable" can report its value
public interface Valuable {

    // Every class that implements Valuable must write this method
    double getValue();
}