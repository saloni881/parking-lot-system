package com.parkinglot.strategy;

public abstract class PricingStrategy {
    public abstract double calculateFee(long hours);
}