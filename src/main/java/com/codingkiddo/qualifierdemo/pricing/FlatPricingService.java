package com.codingkiddo.qualifierdemo.pricing;

public class FlatPricingService implements PricingService {
    private final String plan;

    public FlatPricingService(String plan) {
        this.plan = plan;
    }

    @Override
    public String plan() {
        return plan;
    }
}
