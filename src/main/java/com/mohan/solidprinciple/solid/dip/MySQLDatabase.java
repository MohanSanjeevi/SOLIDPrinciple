package com.mohan.solidprinciple.solid.dip;

public class MySQLDatabase implements Database{
    @Override
    public void saveUser(String user) {
        System.out.println("Saved user into mysql database");
    }
}
