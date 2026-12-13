package com.mohan.solidprinciple.solid.liskov.service;

public class PaymentClient {

    public void processPayments(Payment payment){
        payment.pay();
        payment.refund();
    }

    public void processPayments(NonRefundService refund){
        refund.pay();
    }
}
