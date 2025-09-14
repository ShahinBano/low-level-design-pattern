package org.example.StrategyPattern.GoodCode;

public class DebitCard implements PaymentStrategy{

    @Override
    public void processPayment() {
        System.out.println("Making payment via debit card");
    }
}
