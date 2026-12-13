package com.mohan.solidprinciple.solid.dip;

public class Main {
    static void main() {
        UserServiceClient u1 = new UserServiceClient(new MongoDBDatabase());

        u1.saveUser("Mohan");

        UserServiceClient u2 = new UserServiceClient(new MySQLDatabase());
        u2.saveUser("Sanjeevi");
    }
}
