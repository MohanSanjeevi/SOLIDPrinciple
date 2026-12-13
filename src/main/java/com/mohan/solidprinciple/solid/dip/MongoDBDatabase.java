package com.mohan.solidprinciple.solid.dip;

public class MongoDBDatabase implements Database{

    @Override
    public void saveUser(String user) {
        System.out.println( "save user in mongo database "+user);
    }
}
