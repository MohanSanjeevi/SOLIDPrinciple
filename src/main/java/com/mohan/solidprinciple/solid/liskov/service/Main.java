package com.mohan.solidprinciple.solid.liskov.service;

import java.util.List;

public class Main {

    static void main() {
        PaymentClient client = new PaymentClient();
        List<Payment> paymentList = List.of(new CCPayments(), new UPIPayment());

        for (Payment payment : paymentList){
            client.processPayments(payment);
        }

        NonRefundService nonRefundService = new CryptoPayment();
        client.processPayments(nonRefundService);
    }
}
