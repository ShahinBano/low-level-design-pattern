package org.example.BehaviouralPattern.OvserverPattern;

public class DisplayDevices implements Observer{

    String name;

    public DisplayDevices(String deviceName){
        this.name = deviceName;
    }

    @Override
    public void update(float temp) {
        System.out.println("Temp on "+name+" is "+temp);
    }
}
