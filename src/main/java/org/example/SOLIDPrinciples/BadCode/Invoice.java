package org.example.SOLIDPrinciples.BadCode;

public class Invoice {

    private double amount;

    public Invoice(double amount) {
        this.amount = amount;
    }

    public void generateInvoice(){
        System.out.println("Invoice generated and printed for amount " +amount);
    }

    public void saveToDataBase(){
        System.out.println("Saving invoice to Database");
    }
    public void sendEmailNotification(){
        System.out.println("Sending email notification for invoice ");
    }
}
