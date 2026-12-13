package com.mohan.solidprinciple.solid.liskov.service;

public class CryptoPayment implements NonRefundService{
    @Override
    public void pay() {
        System.out.println(" Crypto Payment Processed");
    }
}
