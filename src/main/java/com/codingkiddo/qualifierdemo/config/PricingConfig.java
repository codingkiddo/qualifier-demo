package com.codingkiddo.qualifierdemo.config;

import com.codingkiddo.qualifierdemo.pricing.FlatPricingService;
import com.codingkiddo.qualifierdemo.pricing.PricingService;
import com.codingkiddo.qualifierdemo.qualifiers.Tenant;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PricingConfig {

    @Bean
    @Tenant("acme")
    public PricingService acmePricing() {
        return new FlatPricingService("acme-basic");
    }

    @Bean
    @Tenant("globex")
    public PricingService globexPricing() {
        return new FlatPricingService("globex-pro");
    }
}
