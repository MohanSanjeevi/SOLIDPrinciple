package com.mohan.solidprinciple.solid.services.impl;

import com.mohan.solidprinciple.solid.services.PaymentService;

public class NetbankingServiceImpl implements PaymentService {

    @Override
    public void processPayment() {
        System.out.println(" net banking payment service impl");
    }
}
