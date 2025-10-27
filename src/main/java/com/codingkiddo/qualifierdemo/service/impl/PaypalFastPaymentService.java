package com.codingkiddo.qualifierdemo.service.impl;

import com.codingkiddo.qualifierdemo.qualifiers.Fast;
import com.codingkiddo.qualifierdemo.service.PaymentService;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Fast
@Qualifier("fastService")
public class PaypalFastPaymentService implements PaymentService {
    @Override
    public String id() {
        return "paypal-fast";
    }
}
