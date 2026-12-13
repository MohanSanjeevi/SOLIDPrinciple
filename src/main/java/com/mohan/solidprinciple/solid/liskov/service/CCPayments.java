package com.mohan.solidprinciple.solid.liskov.service;

public class CCPayments implements Payment{

    @Override
    public void pay() {
        System.out.println(" CC Payment process");
    }

    @Override
    public void refund() {
        System.out.println(" CC Refund process");
    }
}
