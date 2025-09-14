package org.example.BehaviouralPattern.OvserverPattern;

public interface Subject {
    void attach(Observer obs);
    void detach(Observer obs);
    void notifyObservers();
}
