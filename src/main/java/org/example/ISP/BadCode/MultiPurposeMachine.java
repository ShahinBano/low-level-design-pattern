package org.example.ISP.BadCode;

public class MultiPurposeMachine implements Machine {

    @Override
    public void print(Document documented) {
        System.out.println("Printing document...........!");
    }

    @Override
    public void scan(Document document) {
        System.out.println("Scanning document...........!");
    }

    @Override
    public void copy(Document document) {
        System.out.println("Scanning document...........!");
    }
}
