package com.parkinglot.strategy;

public class BikePricing extends PricingStrategy {

    private static final double RATE = 10.0; // ₹10 per hour
    @Override
    public double calculateFee(long hours) {
        return hours * RATE;
    }
}