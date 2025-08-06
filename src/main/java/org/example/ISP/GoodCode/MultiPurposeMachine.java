package org.example.ISP.GoodCode;

import org.example.ISP.BadCode.Document;
import org.example.ISP.BadCode.Machine;

public class MultiPurposeMachine implements Printer,Scanner,Copier {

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
