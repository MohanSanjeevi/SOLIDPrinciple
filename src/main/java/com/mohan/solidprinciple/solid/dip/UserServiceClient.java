package com.mohan.solidprinciple.solid.dip;


public class UserServiceClient {
    Database database;

    public UserServiceClient(Database database){
        this.database = database;
    }

    void saveUser(String user){
        database.saveUser(user);
    }
}
