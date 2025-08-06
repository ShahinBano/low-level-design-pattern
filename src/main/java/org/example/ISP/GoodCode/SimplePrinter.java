package org.example.ISP.GoodCode;

import org.example.ISP.BadCode.Document;

public class SimplePrinter implements Printer{
    @Override
    public void print(Document document) {
        System.out.println("Printing document");
    }
}
