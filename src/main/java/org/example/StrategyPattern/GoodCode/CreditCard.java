package org.example.StrategyPattern.GoodCode;

public class CreditCard implements PaymentStrategy{
    @Override
    public void processPayment() {
        System.out.println("Making payment via credit card");
    }
}
