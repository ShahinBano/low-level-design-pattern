package org.example.OCP.GoodCode;

public class Client {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        PaymentMethod creditCard =  new CreditCard();
        processor.processPayment(creditCard, 500);

    }
}
