package com.codingkiddo.qualifierdemo.web;

import com.codingkiddo.qualifierdemo.qualifiers.Fast;
import com.codingkiddo.qualifierdemo.qualifiers.Stripe;
import com.codingkiddo.qualifierdemo.qualifiers.Tenant;
import com.codingkiddo.qualifierdemo.pricing.PricingService;
import com.codingkiddo.qualifierdemo.service.PaymentService;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PaymentController {

    private final PaymentService fastService;
    private final PaymentService stripePrimary;
    private final PricingService acmePricing;
    private final PricingService globexPricing;
    private final List<PaymentService> allServices;
    private final List<PaymentService> stripeServices;

    public PaymentController(
            @Fast @Qualifier("fastService") PaymentService fastService,
            @Stripe PaymentService stripePrimary,
            @Tenant("acme") PricingService acmePricing,
            @Tenant("globex") PricingService globexPricing,
            List<PaymentService> allServices,
            @Stripe List<PaymentService> stripeServices) {
        this.fastService = fastService;
        this.stripePrimary = stripePrimary;
        this.acmePricing = acmePricing;
        this.globexPricing = globexPricing;
        this.allServices = allServices;
        this.stripeServices = stripeServices;
    }

    @GetMapping("/who/fast")
    public Map<String, String> fast() {
        return Map.of("bean", fastService.id());
    }

    @GetMapping("/who/stripe-default")
    public Map<String, String> stripeDefault() {
        return Map.of("bean", stripePrimary.id());
    }

    @GetMapping("/who/all")
    public List<String> all() {
        return allServices.stream().map(PaymentService::id).toList();
    }

    @GetMapping("/who/stripe")
    public List<String> stripe() {
        return stripeServices.stream().map(PaymentService::id).toList();
    }

    @GetMapping("/pricing")
    public Map<String, String> pricing() {
        return Map.of(
                "acme", acmePricing.plan(),
                "globex", globexPricing.plan()
        );
    }
}
