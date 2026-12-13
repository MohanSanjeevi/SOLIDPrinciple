package com.mohan.solidprinciple.solid.isp;

public class BackendDeveloper implements Coder, Tester{
    @Override
    public void writeCode() {
        System.out.println("developer devloped code");
    }

    @Override
    public void testCode() {
        System.out.println(" Developer tested code ");
    }
}
