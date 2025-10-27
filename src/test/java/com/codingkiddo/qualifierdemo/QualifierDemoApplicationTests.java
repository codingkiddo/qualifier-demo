package com.codingkiddo.qualifierdemo;

import com.codingkiddo.qualifierdemo.pricing.PricingService;
import com.codingkiddo.qualifierdemo.qualifiers.Fast;
import com.codingkiddo.qualifierdemo.qualifiers.Stripe;
import com.codingkiddo.qualifierdemo.qualifiers.Tenant;
import com.codingkiddo.qualifierdemo.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class QualifierDemoApplicationTests {

    @Autowired @Fast
    PaymentService fast;

    @Autowired @Stripe
    PaymentService stripe;

    @Autowired @Tenant("acme")
    PricingService acmePricing;

    @Autowired @Tenant("globex")
    PricingService globexPricing;

    @Autowired @Stripe
    List<PaymentService> stripeServices;

    @Test
    void wiringWorks() {
        assertThat(fast.id()).contains("fast");
        assertThat(stripe.id()).startsWith("stripe");
        assertThat(acmePricing.plan()).isEqualTo("acme-basic");
        assertThat(globexPricing.plan()).isEqualTo("globex-pro");
        assertThat(stripeServices).extracting(PaymentService::id)
                .allMatch(id -> id.startsWith("stripe"));
    }
}
