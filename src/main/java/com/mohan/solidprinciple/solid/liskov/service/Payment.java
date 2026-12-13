package com.mohan.solidprinciple.solid.liskov.service;

public interface Payment extends NonRefundService{

    void refund();
}
