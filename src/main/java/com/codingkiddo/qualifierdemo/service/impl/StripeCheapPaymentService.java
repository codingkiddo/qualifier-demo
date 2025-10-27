package com.codingkiddo.qualifierdemo.service.impl;

import com.codingkiddo.qualifierdemo.qualifiers.Stripe;
import com.codingkiddo.qualifierdemo.service.PaymentService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Stripe
@Primary
public class StripeCheapPaymentService implements PaymentService {
    @Override
    public String id() {
        return "stripe-cheap";
    }
}
