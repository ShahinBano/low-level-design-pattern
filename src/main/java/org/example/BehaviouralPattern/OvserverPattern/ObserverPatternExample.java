package org.example.BehaviouralPattern.OvserverPattern;

public class ObserverPatternExample {
    public static void main(String[] args) {
        //Create a Publisher
        WeatherStation weatherStation = new WeatherStation();

        //Create Subscriber
        DisplayDevices displayDevices = new DisplayDevices("Samsung");

        MobileDevice mobileDevice = new MobileDevice();

        //Attah
        weatherStation.attach(displayDevices);
        weatherStation.attach(mobileDevice);

        weatherStation.setTemperature(25);

        //Detach
        weatherStation.detach(mobileDevice);

        weatherStation.setTemperature(26);

    }
}
