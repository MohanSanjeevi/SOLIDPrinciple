package com.mohan.solidprinciple.solid.services.impl;

import com.mohan.solidprinciple.solid.services.PaymentService;

public class UpiServiceImpl implements PaymentService {

    @Override
    public void processPayment() {
        System.out.println("UPI Payment process");
    }
}
