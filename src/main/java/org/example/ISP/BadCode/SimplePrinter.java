package org.example.ISP.BadCode;

public class SimplePrinter implements Machine {
    @Override
    public void print(Document documented) {
        System.out.println("Printing document...........!");
    }

    @Override
    public void scan(Document document) {
         throw new UnsupportedOperationException("Scan not Supported......!");
    }

    @Override
    public void copy(Document document) {
        throw new UnsupportedOperationException("Copy not Supported......!");
    }
}
