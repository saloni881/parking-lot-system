package com.parkinglot.strategy;

public class TruckPricing extends PricingStrategy {

    private static final double RATE = 40.0; // ₹40 per hour

    @Override
    public double calculateFee(long hours) {
        return hours * RATE;
    }
}