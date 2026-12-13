package com.mohan.solidprinciple.solid.liskov.service;

public class UPIPayment implements Payment{
    @Override
    public void pay() {
        System.out.println(" UPI Payment process");
    }

    @Override
    public void refund() {
        System.out.println(" UPI Refund process");
    }
}
