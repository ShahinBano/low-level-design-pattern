package org.example.SOLIDPrinciples.GoodCode;

public class Invoice {

    private double amount;

    public Invoice(double amount) {
        this.amount = amount;
    }

    public void generateInvoice(){
        System.out.println("Invoice generated and printed for amount " +amount);
    }


}
