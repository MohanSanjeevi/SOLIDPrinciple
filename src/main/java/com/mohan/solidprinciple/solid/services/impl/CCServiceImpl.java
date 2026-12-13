package com.mohan.solidprinciple.solid.services.impl;

import com.mohan.solidprinciple.solid.services.PaymentService;

public class CCServiceImpl implements PaymentService {

    @Override
    public void processPayment() {
        System.out.println(" Credit Card Payment Service");
    }
}
