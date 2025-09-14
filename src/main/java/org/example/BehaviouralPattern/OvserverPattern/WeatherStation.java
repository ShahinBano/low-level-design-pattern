package org.example.BehaviouralPattern.OvserverPattern;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements  Subject{

    private float temperature;
    private List<Observer> observerList;

    WeatherStation(){
        observerList = new ArrayList<>();

    }

    @Override
    public void attach(Observer obs) {
        observerList.add(obs);
        System.out.println(observerList);
    }

    @Override
    public void detach(Observer obs) {
         observerList.remove(obs);
    }

    public void setTemperature(float temperature){
        this.temperature = temperature;
        notifyObservers();
    }

    @Override
    public void notifyObservers() {
        for (Observer obs : observerList){
            obs.update(temperature);// Rutime polymorphism
        }
    }
}
