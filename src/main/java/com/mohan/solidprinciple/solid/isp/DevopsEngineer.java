package com.mohan.solidprinciple.solid.isp;

public class DevopsEngineer implements Devops{
    @Override
    public void deployeApplication() {
        System.out.println("Devops deployed the application");
    }
}
