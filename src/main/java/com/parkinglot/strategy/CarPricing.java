package com.parkinglot.strategy;

public class CarPricing extends PricingStrategy {

    private static final double RATE = 20.0; // ₹20 per hour

    @Override
    public double calculateFee(long hours) {
        return hours * RATE;
    }
}