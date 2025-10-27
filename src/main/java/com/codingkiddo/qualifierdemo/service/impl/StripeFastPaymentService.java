package com.codingkiddo.qualifierdemo.service.impl;

import com.codingkiddo.qualifierdemo.qualifiers.StripeFast;
import com.codingkiddo.qualifierdemo.service.PaymentService;
import org.springframework.stereotype.Component;

@Component
@StripeFast
public class StripeFastPaymentService implements PaymentService {
    @Override
    public String id() {
        return "stripe-fast";
    }
}
